import java.util.ArrayList;
import java.util.List;

public class Main {

    void main(String[] args) {

        List<Alternativa> alternativasP1 = List.of(
                new Alternativa('a', "Reserva de emergência ou segurança", 1),
                new Alternativa('b', "Realizar um sonho ou compra em 1 a 3 anos", 2),
                new Alternativa('c', "Aumentar o patrimônio no longo prazo", 3)
                );

        Pergunta pergunta1 = new Pergunta(1, "Qual é o principal objetivo com este dinheiro?", alternativasP1);
        List<Alternativa> alternativasP2 = List.of(
                new Alternativa('a', "Menos de 1 ano", 1),
                new Alternativa('b', "De 1 a 5 anos", 2),
                new Alternativa('c', "Mais de 5 anos", 3)
        );

        Pergunta pergunta2 = new Pergunta(2, "Em quanto tempo você pretende usar esse dinheiro?", alternativasP2);
        List<Alternativa> alternativasP3 = List.of(
                new Alternativa('a', "Resgataria para evitar mais perdas", 1),
                new Alternativa('b', "Esperaria sem mexer", 2),
                new Alternativa('c', "Aproveitaria para aplicar mais", 3)
        );

        Pergunta pergunta3 = new Pergunta(3, "Se o seu investimento caísse 15% em um mês, você:", alternativasP3);
        List<Alternativa> alternativasP4 = List.of(
                new Alternativa('a', "Até 10%", 1),
                new Alternativa('b', "Entre 10% e 30%", 2),
                new Alternativa('c', "Mais de 30%", 3)
        );

        Pergunta pergunta4 = new Pergunta(4, "Qual parte da sua renda mensal você consegue deixar investida?", alternativasP4);
        List<Alternativa> alternativasP5 = List.of(
                new Alternativa('a', "Não tenho", 1),
                new Alternativa('b', "Tenho parte", 2),
                new Alternativa('c', "Tenho e ela está garantida", 3)
        );

        Pergunta pergunta5 = new Pergunta(5, "Você já tem reserva de emergência para alguns meses de gastos?", alternativasP5);
        List<Alternativa> alternativasP6 = List.of(
                new Alternativa('a', "Nenhuma", 1),
                new Alternativa('b', "Poupança ou Tesouro Direto", 2),
                new Alternativa('c', "Ações, fundos ou outros produtos de maior risco", 3)
        );

        Pergunta pergunta6 = new Pergunta(6, "Qual é a sua experiência com investimentos?", alternativasP6);
        List<Alternativa> alternativasP7 = List.of(
                new Alternativa('a', "Não", 1),
                new Alternativa('b', "Mais ou menos", 2),
                new Alternativa('c', "Sim", 3)
        );

        Pergunta pergunta7 = new Pergunta(7, "Você entende a diferença entre renda fixa e renda variável?", alternativasP7);
        List<Alternativa> alternativasP8 = List.of(
                new Alternativa('a', "Um rendimento estável, mesmo que menor", 1),
                new Alternativa('b', "Um equilíbrio entre estabilidade e ganho", 2),
                new Alternativa('c', "O maior ganho possível, mesmo com oscilações fortes", 3)
        );

        Pergunta pergunta8 = new Pergunta(8, "Entre estas opções de retorno, qual você preferiria?", alternativasP8);
        List<Alternativa> alternativasP9 = List.of(
                new Alternativa('a', "Ficaria muito preocupado e não suportaria", 1),
                new Alternativa('b', "Ficaria incomodado, mas esperaria", 2),
                new Alternativa('c', "Ficaria tranquilo, porque faz parte do processo", 3)
        );

        Pergunta pergunta9 = new Pergunta(9, "Se, ao final de um ano, seu investimento estivesse 20% abaixo do valor inicial, você:", alternativasP9);
        List<Alternativa> alternativasP10 = List.of(
                new Alternativa('a', "Nenhum", 1),
                new Alternativa('b', "Básico", 2),
                new Alternativa('c', "Avançado", 3)
        );
        Pergunta pergunta10 = new Pergunta(10, "Qual é o seu nível de conhecimento sobre a bolsa de valores?", alternativasP10);

        List<Pergunta> perguntas = List.of(pergunta1, pergunta2, pergunta3, pergunta4, pergunta5, pergunta6, pergunta7, pergunta8, pergunta9, pergunta10);
        Questionario questionario = new Questionario("Descubra seu Perfil Investidor", perguntas);

        Console console = new Console(questionario);
        console.iniciar();
    }

}
