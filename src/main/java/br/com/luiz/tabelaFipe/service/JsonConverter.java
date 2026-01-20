package br.com.luiz.tabelaFipe.service;

import java.util.List;

public interface JsonConverter {
  <T> T getData(String json, Class<T> targetClass);

  <T> List<T> getList(String json, Class<T> targetClass);
}
