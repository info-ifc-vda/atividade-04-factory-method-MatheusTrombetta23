package pagamento.model;

public class ResultadoPagamento {
    public boolean aprovado;
    public String codigoAutorizacao;
    public String mensagem;
    public String metodo;

    public ResultadoPagamento(boolean aprovado, String codigoAutorizacao, String mensagem, String metodo) {
        this.aprovado = aprovado;
        this.codigoAutorizacao = codigoAutorizacao;
        this.mensagem = mensagem;
        this.metodo = metodo;
    }

    @Override
    public String toString() {
        return "ResultadoPagamento{" +
                "aprovado=" + aprovado +
                ", codigoAutorizacao='" + codigoAutorizacao + '\'' +
                ", mensagem='" + mensagem + '\'' +
                ", metodo='" + metodo + '\'' +
                '}';
    }
}
