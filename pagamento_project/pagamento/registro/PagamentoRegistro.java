package pagamento.registro;

import pagamento.factory.PagamentoFactory;

import java.util.HashMap;
import java.util.Map;

public class PagamentoRegistro {

    private static Map<String, FactoryConstructor> factories = new HashMap<>();

    public static void registrar(String tipo, FactoryConstructor ctor) {
        factories.put(tipo, ctor);
    }

    public static PagamentoFactory obter(String tipo, Object... args) {
        return factories.get(tipo).criar(args);
    }
}
