package padroescomportamentais.mediator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PassageiroTest {

    @Test
    void deveElogiarSetorBagagem() {
        Passageiro passageiro = new Passageiro();
        assertEquals("A Central de Atendimento agradece seu contato.\n" +
                        "O Setor de Bagagem respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>O Setor de Bagagem agradece a mensagem: Ótimo atendimento",
                passageiro.elogiarSetorBagagem("Ótimo atendimento"));
    }

    @Test
    void deveReclamarSetorBagagem() {
        Passageiro passageiro = new Passageiro();
        assertEquals("A Central de Atendimento agradece seu contato.\n" +
                        "O Setor de Bagagem respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>O Setor de Bagagem vai procurar melhorar o serviço da reclamação: Mala extraviada",
                passageiro.reclamarSetorBagagem("Mala extraviada"));
    }

    @Test
    void deveSugerirSetorBagagem() {
        Passageiro passageiro = new Passageiro();
        assertEquals("A Central de Atendimento agradece seu contato.\n" +
                        "O Setor de Bagagem respondeu sua demanda conforme mensagem a seguir.\n" +
                        ">>O Setor de Bagagem vai analisar a sugestão: Mais esteiras",
                passageiro.sugerirSetorBagagem("Mais esteiras"));
    }

}
