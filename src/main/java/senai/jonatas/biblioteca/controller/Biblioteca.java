package senai.jonatas.biblioteca.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import senai.jonatas.biblioteca.entity.Livro;

import java.awt.*;

@RestController
@RequestMapping("/biblioteca")
public class Biblioteca {

    @GetMapping
    public String getBiblioteca(){
        return "Bem-vindo à Biblioteca!";
    }
}
