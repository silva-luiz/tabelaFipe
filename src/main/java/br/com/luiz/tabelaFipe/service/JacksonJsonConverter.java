package br.com.luiz.tabelaFipe.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import java.util.List;

public class JacksonJsonConverter implements JsonConverter{
  private ObjectMapper mapper = new ObjectMapper();


  @Override
  public <T> T getData(String json, Class<T> targetClass) {
    try{
      return mapper.readValue(json, targetClass);
    } catch (JsonProcessingException e) {
      throw new RuntimeException(e);
    }
  }

  @Override
  public <T> List<T> getList(String json, Class<T> targetClass) {
    CollectionType list = mapper.getTypeFactory()
        .constructCollectionType(List.class, targetClass);

    try {
      return mapper.readValue(json, list);
    } catch (JsonProcessingException e) {
      throw new RuntimeException(e);
    }
  }


}
