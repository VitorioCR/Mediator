package padroescomportamentais.mediator;

public class SetorBagagem implements SetorAeroporto {

    private static SetorBagagem instancia = new SetorBagagem();

    private SetorBagagem() {}

    public static SetorBagagem getInstancia() {
        return instancia;
    }

    public String receberReclamacao(String mensagem) {
        return "O Setor de Bagagem vai procurar melhorar o serviço da reclamação: " + mensagem;
    }

    public String receberElogio(String mensagem) {
        return "O Setor de Bagagem agradece a mensagem: " + mensagem;
    }

    public String receberSugestao(String mensagem) {
        return "O Setor de Bagagem vai analisar a sugestão: " + mensagem;
    }
}
