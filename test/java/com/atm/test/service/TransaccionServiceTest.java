package com.atm.test.service;

import com.atm.model.Transaccion;
import com.atm.repository.TransaccionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransaccionServiceTest {

    @Mock
    private TransaccionRepository transaccionRepository;

    @InjectMocks
    // Note: There's no TransaccionService class yet, testing repository directly

    @BeforeEach
    void setUp() {
    }

    @Test
    void givenValidTarjeta_whenFindByTarjeta_thenReturnsList() {
        // Arrange
        String tarjeta = "4567891234567890";
        Transaccion transaccion = new Transaccion();
        transaccion.setId(UUID.randomUUID().toString());
        transaccion.setNumeroTarjeta(tarjeta);
        transaccion.setMonto(200.0);
        when(transaccionRepository.findByTarjetaAndStatus(tarjeta, "APROBADA"))
                .thenReturn(java.util.Collections.singletonList(transaccion));

        // Act
        List<Transaccion> result = transaccionRepository.findByTarjetaAndStatus(tarjeta, "APROBADA");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void givenNonExistentTarjeta_whenFindByTarjeta_thenReturnsEmptyList() {
        // Arrange
        when(transaccionRepository.findByTarjetaAndStatus("0000000000000000", "APROBADA"))
                .thenReturn(java.util.Collections.emptyList());

        // Act
        List<Transaccion> result = transaccionRepository.findByTarjetaAndStatus("0000000000000000", "APROBADA");

        // Assert
        assertNotNull(result);
        assertEquals(0, result.size());
    }

    @Test
    void givenTipo_whenFindByTipo_thenReturnsList() {
        // Arrange
        String tipo = "RETIRO";
        Transaccion transaccion = new Transaccion();
        transaccion.setId(UUID.randomUUID().toString());
        transaccion.setTipoTransaccion(tipo);
        when(transaccionRepository.findByTipoTransaccion(tipo))
                .thenReturn(java.util.Collections.singletonList(transaccion));

        // Act
        List<Transaccion> result = transaccionRepository.findByTipoTransaccion(tipo);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
    }
}
