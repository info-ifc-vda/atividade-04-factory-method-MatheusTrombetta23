package pagamento.produto;

import pagamento.model.ResultadoPagamento;

public interface Pagamento {
    ResultadoPagamento processar(double valor) throws Exception;

    default boolean cancelar() throws Exception {
        return false;
    }
}
