public enum Perfil {
    CONSERVADOR(10, 16),
    MODERADO(17, 23),
    ARROJADO(24, 30);

    private final int pontuacaoMin;
    private final int pontuacaoMax;

    Perfil(int pontuacaoMin, int pontuacaoMax) {
        this.pontuacaoMin = pontuacaoMin;
        this.pontuacaoMax = pontuacaoMax;
    }

    public int getPontuacaoMin() {
        return pontuacaoMin;
    }

    public int getPontuacaoMax() {
        return pontuacaoMax;
    }

    public static Perfil daPontuacao(int pontos) {
        for (Perfil perfil : values()) {
            if (pontos >= perfil.pontuacaoMin && pontos <= perfil.pontuacaoMax) {
                return perfil;
            }
        }
        throw new IllegalArgumentException("Pontuação fora das faixas: " + pontos);
    }
}