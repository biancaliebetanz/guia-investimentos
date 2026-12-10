import java.util.List;

public class Pergunta {
    private int numero;
    private String enunciado;
    private List<Alternativa> alternativas;

    public Pergunta(int numero, String enunciado, List<Alternativa> alternativas, Perfil perfilInvestimento) {
        this.numero = numero;
        this.enunciado = enunciado;
        this.alternativas = alternativas;
    }

    public int getNumero() {
        return numero;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public List<Alternativa> getAlternativas() {
        return alternativas;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public void setAlternativas(List<Alternativa> alternativas) {
        this.alternativas = alternativas;
    }
}
