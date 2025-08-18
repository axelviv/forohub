package com.foly.forohub.controller;

import com.foly.forohub.topico.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @Transactional
    @PostMapping
    public void registrar(@RequestBody @Valid datosRegistroTopico datos){
        repository.save(new Topico(datos));
    }

    @GetMapping
    public Page<datosListadoTopico> listar(@PageableDefault(size = 10, sort = {"fechaCreacion"}) Pageable paginacion){
        return repository.findAll(paginacion).map(datosListadoTopico::new);
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity<Void> actualizar(@PathVariable Long id, @RequestBody @Valid datosActualizacionTopico datos){

        Optional<Topico> topicoOptional = repository.findById(id);

        if (topicoOptional.isPresent()) {
            Topico topico = topicoOptional.get();
            topico.actualizarInformacion(datos);
            return ResponseEntity.ok().build(); // 200 Ok
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){

        Optional<Topico> topicoOptional = repository.findById(id);

        if (topicoOptional.isPresent()){
            repository.deleteById(id);
            return ResponseEntity.ok().build(); // 200 Ok
        }
        else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<datosListadoTopico> detalles(@PathVariable Long id) {
        Optional<Topico> topicoOptional = repository.findById(id);

        if (topicoOptional.isPresent()) {
            Topico topico = topicoOptional.get();
            var datos = new datosListadoTopico(topico);
            return ResponseEntity.ok(datos); // 200 Ok
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }



}


