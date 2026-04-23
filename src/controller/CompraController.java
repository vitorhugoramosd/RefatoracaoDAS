package controller;

import usecase.CalcularTotalCompraUseCase;
import usecase.ResultadoCalculoCompra;

import java.util.HashMap;
import java.util.Map;

public class CompraController {

    private final CalcularTotalCompraUseCase calcularTotalCompraUseCase;

    public CompraController(CalcularTotalCompraUseCase calcularTotalCompraUseCase) {
        this.calcularTotalCompraUseCase = calcularTotalCompraUseCase;
    }

    public Map<String, Object> calcularTotal(Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            Double valor = (Double) request.get("valor");
            String tipoCliente = (String) request.get("tipo_cliente");

            ResultadoCalculoCompra resultado = calcularTotalCompraUseCase.executar(valor, tipoCliente);

            response.put("valor_original", resultado.getValorOriginal());
            response.put("tipo_cliente", resultado.getTipoCliente());
            response.put("valor_final", resultado.getValorFinal());
            response.put("status_code", 200);
            return response;

        } catch (IllegalArgumentException e) {
            response.put("erro", e.getMessage());
            response.put("status_code", 400);
            return response;

        } catch (Exception e) {
            response.put("erro", e.getMessage());
            response.put("status_code", 500);
            return response;
        }
    }
}
