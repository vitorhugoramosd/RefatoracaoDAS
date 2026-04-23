package usecase;

import domain.Compra;
import repository.ConfiguracaoCompraRepository;

public class CalcularTotalCompraUseCase {

    private final ConfiguracaoCompraRepository configuracaoRepository;

    public CalcularTotalCompraUseCase(ConfiguracaoCompraRepository configuracaoRepository) {
        this.configuracaoRepository = configuracaoRepository;
    }

    public ResultadoCalculoCompra executar(double valor, String tipoCliente) {
        Compra compra = new Compra(
                valor,
                tipoCliente,
                configuracaoRepository.getPercentualDescontoVip(),
                configuracaoRepository.getPercentualDescontoAdicional(),
                configuracaoRepository.getValorMinimoCompra()
        );

        double valorFinal = compra.calcularValorFinal();

        return new ResultadoCalculoCompra(
                compra.getValorOriginal(),
                compra.getTipoCliente(),
                valorFinal
        );
    }
}
