package padroescomportamentais.mediator;

public interface SetorAeroporto {
    String receberReclamacao(String mensagem);
    String receberElogio(String mensagem);
    String receberSugestao(String mensagem);
}
