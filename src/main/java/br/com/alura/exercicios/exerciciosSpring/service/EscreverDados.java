package br.com.alura.exercicios.exerciciosSpring.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class EscreverDados {

        ObjectMapper mapper = new ObjectMapper();
        public void escreverDadados(String json, Object objeto){
            try {
                mapper.writeValue(new File(json), objeto);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
