package domain;

public class Compra {

    private final double valorOriginal;
    private final String tipoCliente;
    private final double percentualDescontoVip;
    private final double percentualDescontoAdicional;
    private final double valorMinimo;

    public Compra(double valorOriginal,
                  String tipoCliente,
                  double percentualDescontoVip,
                  double percentualDescontoAdicional,
                  double valorMinimo) {
        if (valorOriginal <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        this.valorOriginal = valorOriginal;
        this.tipoCliente = tipoCliente;
        this.percentualDescontoVip = percentualDescontoVip;
        this.percentualDescontoAdicional = percentualDescontoAdicional;
        this.valorMinimo = valorMinimo;
    }

    public double calcularValorFinal() {
        double total = valorOriginal;

        if (isClienteVip()) {
            total = aplicarDesconto(total, percentualDescontoVip);
        }

        if (temDireitoDescontoAdicional()) {
            total = aplicarDesconto(total, percentualDescontoAdicional);
        }

        total = respeitarValorMinimo(total);

        return arredondar(total);
    }

    public double getValorOriginal() {
        return valorOriginal;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    private boolean isClienteVip() {
        return "VIP".equals(tipoCliente);
    }

    private boolean temDireitoDescontoAdicional() {
        return valorOriginal > 100;
    }

    private double aplicarDesconto(double valor, double percentual) {
        return valor * (1 - percentual);
    }

    private double respeitarValorMinimo(double valor) {
        return Math.max(valor, valorMinimo);
    }

    private double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
