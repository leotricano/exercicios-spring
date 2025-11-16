package br.com.alura.exercicios.exerciciosSpring.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class ConverterDados {
    ObjectMapper mapper = new ObjectMapper();
    public <T> T obterDado(String json, Class<T> classe){
        try {
            return mapper.readValue(new File(json), classe);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
