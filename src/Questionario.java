import java.util.ArrayList;
import java.util.List;

public class Questionario {
    private String nome;
    private List<Pergunta> perguntas;
    private List<Alternativa> respostas;
    private Perfil resultado;

    public Questionario(String nome, List<Pergunta> perguntas) {
        this.nome = nome;
        this.perguntas = perguntas;
        this.respostas = new ArrayList<>();
    }

    public void calcularResultado(){
        int ptPerfil = 0;
        for (Alternativa resposta: respostas) {
            ptPerfil+=resposta.getPeso();
        }
        this.resultado = Perfil.daPontuacao(ptPerfil);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPerguntas(List<Pergunta> perguntas) {
        this.perguntas = perguntas;
    }

    public List<Alternativa> getRespostas() {
        return respostas;
    }

    public void adicionarResposta(Alternativa resposta) {
        this.resultado = null;
        this.respostas.add(resposta);
    }

    public String getNome() {
        return nome;
    }

    public List<Pergunta> getPerguntas() {
        return perguntas;
    }

    public Perfil getResultado() {
        if (respostas.size() != perguntas.size()) {
            throw new IllegalStateException();
        }
        if (resultado == null) calcularResultado();
        return resultado;
    }
}
