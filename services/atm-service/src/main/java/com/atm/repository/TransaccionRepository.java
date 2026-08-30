package com.atm.repository;

import com.atm.model.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransaccionRepository extends JpaRepository<Transaccion, String> {

    @Query("SELECT t FROM Transaccion t WHERE t.numeroTarjeta = :tarjeta AND t.status = :status")
    List<Transaccion> findByTarjetaAndStatus(@Param("tarjeta") String tarjeta, @Param("status") String status);

    @Query("SELECT t FROM Transaccion t WHERE t.tipoTransaccion = :tipo")
    List<Transaccion> findByTipoTransaccion(@Param("tipo") String tipo);

    @Query("SELECT t FROM Transaccion t WHERE t.status = :status")
    List<Transaccion> findByStatus(@Param("status") String status);

    @Query("SELECT t FROM Transaccion t WHERE t.status = 'APROBADA'")
    List<Transaccion> findAprobadas();

    @Query("SELECT t FROM Transaccion t WHERE t.status = 'PENDING'")
    List<Transaccion> findPending();

    @Query("UPDATE Transaccion t SET t.status = :status, t.autorizacion = :autorizacion WHERE t.id = :id")
    int actualizarStatusPorId(@Param("id") String id, @Param("status") String status, @Param("autorizacion") String autorizacion);
}
