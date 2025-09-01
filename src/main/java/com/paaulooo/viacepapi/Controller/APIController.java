package com.paaulooo.viacepapi.Controller;


import com.paaulooo.viacepapi.Service.APIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class APIController {

    @Autowired
    private APIService apiService;

    @GetMapping("/data")
    public ResponseEntity<String> getData(){
        String data = apiService.getData();
        return ResponseEntity.ok(apiService.getData());
    }

}
