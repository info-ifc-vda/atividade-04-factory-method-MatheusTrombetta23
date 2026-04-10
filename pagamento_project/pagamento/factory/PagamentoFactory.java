package pagamento.factory;

import pagamento.model.ResultadoPagamento;
import pagamento.produto.Pagamento;

public abstract class PagamentoFactory {

    public abstract Pagamento criarPagamento();

    public ResultadoPagamento executar(double valor) throws Exception {
        Pagamento pagamento = criarPagamento();
        return pagamento.processar(valor);
    }
}
