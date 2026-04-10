package pagamento.registro;

import pagamento.factory.PagamentoFactory;

public interface FactoryConstructor {
    PagamentoFactory criar(Object... args);
}
