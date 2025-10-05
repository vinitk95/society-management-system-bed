package com.society.management.service;

import com.society.management.entity.Bill;
import com.society.management.entity.Payment;
import com.society.management.entity.Payment.PaymentMethod;
import com.society.management.entity.Payment.PaymentStatus;
import com.society.management.repository.BillRepository;
import com.society.management.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private BillRepository billRepository;
    
    public List<Payment> getAllPayments() {
        return paymentRepository.findByIsActiveTrue();
    }
    
    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }
    
    public List<Payment> getPaymentsByBill(Long billId) {
        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Bill not found with id: " + billId));
        return paymentRepository.findByBill(bill);
    }
    
    public List<Payment> getPaymentsByStatus(PaymentStatus status) {
        return paymentRepository.findByStatus(status);
    }
    
    public List<Payment> getPaymentsByMethod(PaymentMethod method) {
        return paymentRepository.findByMethod(method);
    }
    
    public List<Payment> getPaymentsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return paymentRepository.findByDateRange(startDate, endDate);
    }
    
    public List<Payment> getPaymentsByApartment(Long apartmentId) {
        return paymentRepository.findByApartmentId(apartmentId);
    }
    
    public Payment createPayment(Long billId, BigDecimal amount, PaymentMethod method, 
                               String transactionId, String notes) {
        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new RuntimeException("Bill not found with id: " + billId));
        
        Payment payment = new Payment(bill, amount, LocalDateTime.now(), method);
        payment.setTransactionId(transactionId);
        payment.setNotes(notes);
        payment.setIsActive(true);
        
        // Update bill status to paid
        bill.setStatus(Bill.BillStatus.PAID);
        bill.setPayment(payment);
        billRepository.save(bill);
        
        return paymentRepository.save(payment);
    }
    
    public Payment updatePayment(Long id, BigDecimal amount, PaymentMethod method, 
                               PaymentStatus status, String transactionId, String notes) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
        
        if (amount != null) {
            payment.setAmount(amount);
        }
        
        if (method != null) {
            payment.setMethod(method);
        }
        
        if (status != null) {
            payment.setStatus(status);
        }
        
        if (transactionId != null) {
            payment.setTransactionId(transactionId);
        }
        
        if (notes != null) {
            payment.setNotes(notes);
        }
        
        return paymentRepository.save(payment);
    }
    
    public Payment updatePaymentStatus(Long id, PaymentStatus status) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
        
        payment.setStatus(status);
        
        // Update bill status based on payment status
        if (status == PaymentStatus.COMPLETED) {
            payment.getBill().setStatus(Bill.BillStatus.PAID);
        } else if (status == PaymentStatus.FAILED) {
            payment.getBill().setStatus(Bill.BillStatus.PENDING);
        }
        
        billRepository.save(payment.getBill());
        return paymentRepository.save(payment);
    }
    
    public void deletePayment(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id: " + id));
        
        // Update bill status back to pending
        payment.getBill().setStatus(Bill.BillStatus.PENDING);
        payment.getBill().setPayment(null);
        billRepository.save(payment.getBill());
        
        payment.setIsActive(false);
        paymentRepository.save(payment);
    }
    
    public BigDecimal getTotalRevenue() {
        Double total = paymentRepository.sumAmountByStatus(PaymentStatus.COMPLETED);
        return total != null ? BigDecimal.valueOf(total) : BigDecimal.ZERO;
    }
    
    public BigDecimal getPendingPayments() {
        Double total = billRepository.sumAmountByStatus(Bill.BillStatus.PENDING);
        return total != null ? BigDecimal.valueOf(total) : BigDecimal.ZERO;
    }
}
