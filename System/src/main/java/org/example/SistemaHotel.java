package org.example;

public class SistemaHotel extends SetorSistema {
    public SistemaHotel(PlataformaReserva p) { super(p); }

    public void reservarQuarto(String quarto) {
        System.out.println(quarto + " bloqueado no sistema do Hotel.");
    }
}