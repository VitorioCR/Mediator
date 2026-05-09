package padroescomportamentais.mediator;

public class CentralAtendimento {

    private static CentralAtendimento instancia = new CentralAtendimento();

    private CentralAtendimento() {}

    public static CentralAtendimento getInstancia() {
        return instancia;
    }

    public String receberElogioSetorBagagem(String mensagem) {
        return "A Central de Atendimento agradece seu contato.\n"+
                "O Setor de Bagagem respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + SetorBagagem.getInstancia().receberElogio(mensagem);
    }

    public String receberReclamacaoSetorBagagem(String mensagem) {
        return "A Central de Atendimento agradece seu contato.\n"+
                "O Setor de Bagagem respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + SetorBagagem.getInstancia().receberReclamacao(mensagem);
    }

    public String receberSugestaoSetorBagagem(String mensagem) {
        return "A Central de Atendimento agradece seu contato.\n"+
                "O Setor de Bagagem respondeu sua demanda conforme mensagem a seguir.\n" +
                ">>" + SetorBagagem.getInstancia().receberSugestao(mensagem);
    }

}
