package com.wayuusoft.facturacion.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/facturar")
public class ApiDianController {

    @GetMapping("/hola")
    public String saludar() {
        return "Hola mundo!";
    }
}
