package com.atm.controller;

import com.atm.model.Transaccion;
import com.atm.repository.TransaccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transacciones")
public class TransaccionController {

    @Autowired
    private TransaccionRepository transaccionRepository;

    @GetMapping
    public ResponseEntity<List<Transaccion>> listarTodos() {
        List<Transaccion> transacciones = transaccionRepository.findAll();
        return ResponseEntity.ok(transacciones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaccion> obtenerPorId(@PathVariable String id) {
        return transaccionRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/tarjeta/{tarjeta}")
    public ResponseEntity<List<Transaccion>> porTarjeta(@PathVariable String tarjeta) {
        List<Transaccion> transacciones = transaccionRepository.findByTarjetaAndStatus(tarjeta, "APROBADA");
        return ResponseEntity.ok(transacciones);
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Transaccion>> porTipo(@PathVariable String tipo) {
        List<Transaccion> transacciones = transaccionRepository.findByTipoTransaccion(tipo);
        return ResponseEntity.ok(transacciones);
    }

    @PostMapping
    @org.springframework.http.HttpStatus.CREATED
    public ResponseEntity<Transaccion> crear(@RequestBody Transaccion transaccion) {
        Transaccion saved = transaccionRepository.save(transaccion);
        return ResponseEntity.status(org.springframework.http.HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}/autorizar")
    public ResponseEntity<Transaccion> autorizar(@PathVariable String id, @RequestBody String autorizacion) {
        if (!transaccionRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        int result = transaccionRepository.actualizarStatusPorId(id, "APROBADA", autorizacion);
        if (result > 0) {
            return ResponseEntity.ok().body(transaccionRepository.findById(id).orElseThrow());
        }
        return ResponseEntity.status(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Transaccion>> porStatus(@PathVariable String status) {
        List<Transaccion> transacciones = transaccionRepository.findByStatus(status);
        return ResponseEntity.ok(transacciones);
    }
}
