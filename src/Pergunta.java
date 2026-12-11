import java.util.List;
import java.util.Optional;

public class Pergunta {
    private int numero;
    private String enunciado;
    private List<Alternativa> alternativas;

    public Pergunta(int numero, String enunciado, List<Alternativa> alternativas) {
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

    public Optional<Alternativa> buscarPorLetra(char letra) {
        return alternativas.stream()
                .filter(a -> a.getLetra() == letra)
                .findFirst();
    }
}
