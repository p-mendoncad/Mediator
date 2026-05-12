package org.example;

public class SistemaPagamento extends SetorSistema {
    public SistemaPagamento(PlataformaReserva p) { super(p); }

    public boolean processar(double valor) {
        System.out.println("Pagamento de R$" + valor + " aprovado pelo Banco.");
        return true;
    }
}
