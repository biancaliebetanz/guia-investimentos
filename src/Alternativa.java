public class Alternativa {
    private char letra;
    private String valor;
    private int peso;

    public Alternativa(char letra, String valor, int peso) {
        this.letra = letra;
        this.valor = valor;
        this.peso = peso;
    }

    public int getPeso() {
        return peso;
    }

    public char getLetra() {
        return letra;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public void setLetra(char letra) {
        this.letra = letra;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

}
