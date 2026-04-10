package pagamento.factory;

import pagamento.produto.CartaoCredito;
import pagamento.produto.Pagamento;

public class CartaoFactory extends PagamentoFactory {

    private String numero, titular, validade, cvv;

    public CartaoFactory(String numero, String titular, String validade, String cvv) {
        this.numero = numero;
        this.titular = titular;
        this.validade = validade;
        this.cvv = cvv;
    }

    @Override
    public Pagamento criarPagamento() {
        return new CartaoCredito(numero, titular, validade, cvv);
    }
}
