package com.society.management.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;

@Service
public class XmlToJson {

  public Object xml2JSON(String xmlString) throws JsonProcessingException {
    XmlMapper xmlMapper = new XmlMapper();
    JsonNode jsonNode = xmlMapper.readTree(xmlString);
    ObjectMapper objectMapper = new ObjectMapper();
    return objectMapper.writeValueAsString(jsonNode);
  }

  static class ErrorResponse {
    private final boolean success;
    private final String data;

    public ErrorResponse(boolean success, String data) {
      this.success = success;
      this.data = data;
    }

    public boolean isSuccess() {
      return success;
    }

    public String getData() {
      return data;
    }
  }
}
