package com.atm.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transacciones")
public class Transaccion {

    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private String id;

    @Column(name = "numero_tarjeta", nullable = false, length = 19)
    private String numeroTarjeta;

    @Column(name = "monto", nullable = false)
    private Double monto;

    @Column(name = "tipo_transaccion", nullable = false, length = 20)
    private String tipoTransaccion;

    @Column(name = "status", nullable = false, length = 20)
    private String status;

    @Column(name = "fecha_transaccion", nullable = false)
    private LocalDateTime fechaTransaccion;

    @Column(name = "autorizacion", length = 100)
    private String autorizacion;

    @Column(name = "terminal_id", nullable = false, length = 20)
    private String terminalId;

    public Transaccion(String numeroTarjeta, Double monto, String tipoTransaccion,
                       String status, LocalDateTime fechaTransaccion, String terminalId) {
        this.id = UUID.randomUUID().toString();
        this.numeroTarjeta = numeroTarjeta;
        this.monto = monto;
        this.tipoTransaccion = tipoTransaccion;
        this.status = status;
        this.fechaTransaccion = fechaTransaccion;
        this.terminalId = terminalId;
    }
}
