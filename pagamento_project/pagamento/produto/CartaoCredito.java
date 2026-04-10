package pagamento.produto;

import pagamento.model.ResultadoPagamento;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class CartaoCredito implements Pagamento {

    private String numero, titular, validade, cvv;

    public CartaoCredito(String numero, String titular, String validade, String cvv) {
        this.numero = numero;
        this.titular = titular;
        this.validade = validade;
        this.cvv = cvv;
    }

    private void validarDados() throws Exception {
        String num = numero.replaceAll("\\s", "");
        if (num.length() < 16) throw new Exception("Número inválido");
    }

    @Override
    public ResultadoPagamento processar(double valor) throws Exception {
        validarDados();
        boolean aprovado = ThreadLocalRandom.current().nextDouble() > 0.1;

        if (!aprovado) {
            return new ResultadoPagamento(false, null, "Recusado", "Cartão");
        }

        String codigo = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return new ResultadoPagamento(true, codigo, "Aprovado", "Cartão");
    }
}
