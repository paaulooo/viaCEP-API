package com.paaulooo.viacepapi.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class APIService {

    @Autowired
    private RestTemplate restTemplate;

    public String getData(){
        String url = "https://viacep.com.br/ws/02855010/json/";
        ResponseEntity<String> responseEntity = restTemplate.getForEntity(url, String.class);
        return responseEntity.getBody();
    }
}
