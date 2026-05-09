package padroescomportamentais.mediator;

public class Pessoa {

    public String elogiarSetorBagagem(String mensagem) {
        return CentralAtendimento.getInstancia().receberElogioSetorBagagem(mensagem);
    }

    public String reclamarSetorBagagem(String mensagem) {
        return CentralAtendimento.getInstancia().receberReclamacaoSetorBagagem(mensagem);
    }

    public String sugerirSetorBagagem(String mensagem) {
        return CentralAtendimento.getInstancia().receberSugestaoSetorBagagem(mensagem);
    }

}
