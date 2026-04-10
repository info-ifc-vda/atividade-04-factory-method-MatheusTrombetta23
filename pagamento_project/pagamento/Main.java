package pagamento;

import pagamento.factory.*;
import pagamento.model.ResultadoPagamento;
import pagamento.registro.PagamentoRegistro;

import java.util.Calendar;

public class Main {
    public static void main(String[] args) throws Exception {

        PagamentoRegistro.registrar("cartao", (a) ->
                new CartaoFactory((String) a[0], (String) a[1], (String) a[2], (String) a[3])
        );

        PagamentoRegistro.registrar("boleto", (a) ->
                new BoletoFactory((String) a[0], (java.util.Date) a[1])
        );

        var cartao = PagamentoRegistro.obter(
                "cartao",
                "4111111111111111",
                "JOAO",
                "12/27",
                "123"
        );

        ResultadoPagamento r1 = cartao.executar(100);
        System.out.println(r1);

        var cal = Calendar.getInstance();
        cal.add(Calendar.DATE, 3);

        var boleto = PagamentoRegistro.obter("boleto", "12345678909", cal.getTime());

        ResultadoPagamento r2 = boleto.executar(200);
        System.out.println(r2);
    }
}
