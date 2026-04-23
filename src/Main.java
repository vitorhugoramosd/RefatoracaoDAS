import controller.CompraController;
import repository.ConfiguracaoCompraRepository;
import usecase.CalcularTotalCompraUseCase;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        ConfiguracaoCompraRepository repository = new ConfiguracaoCompraRepository();
        CalcularTotalCompraUseCase useCase = new CalcularTotalCompraUseCase(repository);
        CompraController controller = new CompraController(useCase);

        imprimir("Cliente VIP com compra acima de 100",
                controller.calcularTotal(criarRequest(200.0, "VIP")));

        imprimir("Cliente NORMAL com compra acima de 100",
                controller.calcularTotal(criarRequest(200.0, "NORMAL")));

        imprimir("Cliente VIP com compra pequena",
                controller.calcularTotal(criarRequest(50.0, "VIP")));

        imprimir("Compra que resultaria abaixo do valor mínimo",
                controller.calcularTotal(criarRequest(5.0, "NORMAL")));

        imprimir("Valor inválido",
                controller.calcularTotal(criarRequest(-10.0, "NORMAL")));
    }

    private static Map<String, Object> criarRequest(double valor, String tipoCliente) {
        Map<String, Object> request = new HashMap<>();
        request.put("valor", valor);
        request.put("tipo_cliente", tipoCliente);
        return request;
    }

    private static void imprimir(String descricao, Map<String, Object> resposta) {
        System.out.println(descricao + " -> " + resposta);
    }
}
