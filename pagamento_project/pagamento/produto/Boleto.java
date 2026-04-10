package pagamento.produto;

import java.util.Date;
import java.util.concurrent.ThreadLocalRandom;
import pagamento.model.ResultadoPagamento;

public class Boleto implements Pagamento {

    private String cpfCnpj;
    private Date vencimento;
    private String codigo;

    public Boleto(String cpfCnpj, Date vencimento) {
        this.cpfCnpj = cpfCnpj;
        this.vencimento = vencimento;
        this.codigo = gerarCodigo();
    }

    private String gerarCodigo() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 47; i++) {
            sb.append(ThreadLocalRandom.current().nextInt(10));
        }
        return sb.toString();
    }

    @Override
    public ResultadoPagamento processar(double valor) {
        return new ResultadoPagamento(true, codigo, "Boleto gerado", "Boleto");
    }
}
