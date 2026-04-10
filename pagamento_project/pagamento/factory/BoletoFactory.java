package pagamento.factory;

import pagamento.produto.Boleto;
import pagamento.produto.Pagamento;

import java.util.Date;

public class BoletoFactory extends PagamentoFactory {

    private String cpfCnpj;
    private Date vencimento;

    public BoletoFactory(String cpfCnpj, Date vencimento) {
        this.cpfCnpj = cpfCnpj;
        this.vencimento = vencimento;
    }

    @Override
    public Pagamento criarPagamento() {
        return new Boleto(cpfCnpj, vencimento);
    }
}
