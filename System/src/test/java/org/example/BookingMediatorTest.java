package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class BookingMediatorTest {

    private BookingMediator mediator;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        mediator = new BookingMediator();
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @Test
    void testeInstanciaSetorSistema() {
        assertNotNull(new SistemaPagamento(mediator));
        assertNotNull(new SistemaHotel(mediator));
    }

    @Test
    void testeLogicaPagamento() {
        SistemaPagamento pg = new SistemaPagamento(null);
        double valor = 150.0;

        boolean resultado = pg.processar(valor);

        assertTrue(resultado);
        assertEquals("Pagamento de R$150.0 aprovado pelo Banco.", outputStreamCaptor.toString().trim());
    }

    @Test
    void testeLogicaHotel() {
        SistemaHotel hotel = new SistemaHotel(null);
        hotel.reservarQuarto("Quarto 302");

        assertEquals("Quarto 302 bloqueado no sistema do Hotel.", outputStreamCaptor.toString().trim());
    }
}