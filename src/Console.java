import java.util.Optional;
import java.util.Scanner;

public class Console {
    private Questionario questionario;
    private Scanner scanner;

    public Console(Questionario questionario) {
        this.questionario = questionario;
    }

    private void encerrar() {
        scanner.close();
    }

    public void iniciar() {
        System.out.print("""
                # GUIA DO INVESTIDOR #
                
                Bem-vindo ao Guia Interativo de Investimentos!
                Responda às perguntas a seguir para descobrir o seu perfil de investidor.
                Aviso: este questionário tem fins educativos e não é uma recomendação de investimento.
                
                # ----------------- #
                
                """);

        scanner = new Scanner(System.in);
        for (Pergunta pergunta: questionario.getPerguntas()) {
            System.out.printf("%d. %s\n", pergunta.getNumero(), pergunta.getEnunciado());

            for (Alternativa a : pergunta.getAlternativas()) {
                System.out.printf("%c) %s;%n", a.getLetra(), a.getValor());
            }

            System.out.print("Resposta: ");
            char alternativa = scanner.nextLine().trim().charAt(0);
            Optional<Alternativa> resposta = pergunta.buscarPorLetra(alternativa);

            while (resposta.isEmpty()) {
                System.out.print("Alternativa não reconhecida. Tente novamente: ");
                alternativa = scanner.nextLine().trim().charAt(0);
                resposta = pergunta.buscarPorLetra(alternativa);
            }

            questionario.adicionarResposta(resposta.get());
            System.out.println();        }
        Perfil resultado = questionario.getResultado();
        System.out.printf("Obrigada por responder o questionário. Seu perfil de investidor é... %s !", resultado);
        encerrar();
    }
}
