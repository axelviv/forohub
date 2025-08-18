package com.foly.forohub.controller;

import com.foly.forohub.topico.Topico;
import com.foly.forohub.topico.TopicoRepository;
import com.foly.forohub.topico.datosRegistroTopico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @Transactional
    @PostMapping
    public void registrar(@RequestBody datosRegistroTopico datos){
        repository.save(new Topico(datos));
    }



}
