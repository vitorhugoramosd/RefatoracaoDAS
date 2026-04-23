package usecase;

public class ResultadoCalculoCompra {

    private final double valorOriginal;
    private final String tipoCliente;
    private final double valorFinal;

    public ResultadoCalculoCompra(double valorOriginal, String tipoCliente, double valorFinal) {
        this.valorOriginal = valorOriginal;
        this.tipoCliente = tipoCliente;
        this.valorFinal = valorFinal;
    }

    public double getValorOriginal() {
        return valorOriginal;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public double getValorFinal() {
        return valorFinal;
    }
}
