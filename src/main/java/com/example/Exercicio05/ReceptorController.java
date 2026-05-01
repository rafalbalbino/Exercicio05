package com.example.Exercicio05;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReceptorController {

        @PostMapping("/enviar")
        public String receber (@RequestBody String mensagem) {
                return "Middleware confirmou: mensagem " + mensagem + "foi recebida com sucesso!";
        }
}
