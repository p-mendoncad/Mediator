package org.example;

public class BookingMediator implements PlataformaReserva {
    private SistemaPagamento pagamento;
    private SistemaHotel hotel;

    @Override
    public void finalizarReserva(double valor, String quarto, String emailCliente) {
        if (pagamento.processar(valor)) {
            hotel.reservarQuarto(quarto);
            System.out.println("### Reserva concluída com sucesso! ###");
        } else {
            System.out.println("Erro: Pagamento recusado.");
        }
    }
}