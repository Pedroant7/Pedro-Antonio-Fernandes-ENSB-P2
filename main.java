import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        System.out.println("QUIZ DE FUTEBOL");
        System.out.println("Faculdade: UNIFAN");
        System.out.println("Disciplina: Algoritmos e Linguagem de Programação II");
        System.out.println("Aluno: Pedro Antônio Fernandes Sousa Lima");
        System.out.println("Professor: Brenno Pimenta da Costa");

        List<Questao> questoes = criarQuestoes();
        System.out.printf("%nBora jogar? São %d perguntas. Responda com uma letra de A a E.%n",
                questoes.size());
        int acertos = 0;
        try {
            for (int i = 0; i < questoes.size(); i++) {
                Questao questao = questoes.get(i);
                System.out.printf("%nPergunta %d de %d%n", i + 1, questoes.size());
                questao.escrevaQuestao();
                String resposta = questao.leiaResposta();
                if (questao.isCorreta(resposta)) {
                    acertos++;
                }
            }
        } catch (NoSuchElementException fimDaEntrada) {
            System.out.println("O jogo terminou antes da última pergunta.");
            return;
        }

        // O uso de 100.0 preserva as casas decimais na divisão.
        double porcentagem = acertos * 100.0 / questoes.size();
        System.out.printf("%nFim de jogo! Você acertou %d de %d perguntas.%n", acertos, questoes.size());
        System.out.printf(Locale.forLanguageTag("pt-BR"), "Aproveitamento: %.2f%%%n", porcentagem);
        System.out.println("Valeu por jogar!");
    }

    // Preenche os campos da classe Questao fornecida pelo professor.
    private static Questao criarQuestao(String pergunta, String a, String b, String c,
                                        String d, String e, String correta) {
        Questao questao = new Questao();
        questao.pergunta = pergunta;
        questao.opcaoA = "A) " + a;
        questao.opcaoB = "B) " + b;
        questao.opcaoC = "C) " + c;
        questao.opcaoD = "D) " + d;
        questao.opcaoE = "E) " + e;
        questao.correta = correta;
        return questao;
    }

    private static List<Questao> criarQuestoes() {
        List<Questao> questoes = new ArrayList<>();
        questoes.add(criarQuestao(
                "Na hora do apito inicial, quantos jogadores tem um time completo, contando o goleiro?",
                "9", "10", "11", "12", "8", "C"));
        questoes.add(criarQuestao(
                "O juiz mostrou um cartão e o jogador teve que sair de campo. De que cor era o cartão?",
                "Vermelho", "Amarelo", "Azul", "Verde", "Branco", "A"));
        questoes.add(criarQuestao(
                "Sem contar os acréscimos, quanto dura o primeiro tempo de um jogo de futebol profissional?",
                "30 minutos", "35 minutos", "40 minutos", "45 minutos", "50 minutos", "D"));
        questoes.add(criarQuestao(
                "A bola saiu pela lateral. Como o jogador deve usar as mãos para fazer a cobrança?",
                "Só com a direita", "Com as duas mãos", "Só com a esquerda", "Com qualquer uma das mãos", "Com nenhuma", "B"));
        questoes.add(criarQuestao(
                "O goleiro espalmou um chute e a bola saiu pela linha de fundo, ao lado da trave. O que o time que chutou vai cobrar?",
                "Tiro de meta", "Arremesso lateral", "Tiro livre indireto", "Saída de bola", "Escanteio", "E"));
        questoes.add(criarQuestao(
                "O juiz apitou para começar o jogo. De onde sai o primeiro toque na bola?",
                "Do centro do campo", "Da marca do pênalti", "Da pequena área", "Do canto do campo", "Da linha lateral", "A"));
        questoes.add(criarQuestao(
                "Antes do jogo, o que o jogador coloca por dentro do meião para proteger a canela?",
                "Braçadeira", "Luva", "Munhequeira", "Caneleira", "Chuteira", "D"));
        questoes.add(criarQuestao(
                "Um jogador entrou em campo com a braçadeira de capitão. Qual é a função dele no time?",
                "Escolher o árbitro", "Representar os jogadores em campo", "Cobrar todo pênalti", "Fazer as substituições", "Marcar os acréscimos", "B"));
        questoes.add(criarQuestao(
                "No fim do campeonato, quem leva o título de artilheiro?",
                "Quem recebe menos cartões", "Quem defende mais pênaltis", "Quem dá mais passes", "Quem joga mais minutos", "Quem faz mais gols", "E"));
        questoes.add(criarQuestao(
                "Um atacante fez os três gols da vitória por 3 a 0. Qual expressão em inglês descreve o feito?",
                "Play-off", "Fair play", "Hat-trick", "Kick-off", "Tie-break", "C"));
        questoes.add(criarQuestao(
                "O atacante passou pelo zagueiro com a bola colada no pé. Como se chama essa jogada?",
                "Desarme", "Drible", "Defesa", "Cabeceio", "Recuo", "B"));
        questoes.add(criarQuestao(
                "Na final da Copa do Mundo masculina de 2002, qual seleção levantou a taça?",
                "Itália", "França", "Alemanha", "Brasil", "Argentina", "D"));
        questoes.add(criarQuestao(
                "Agora uma daqui de Goiânia. Qual destes clubes é da nossa cidade?",
                "Goiás Esporte Clube", "Santos Futebol Clube", "Cruzeiro Esporte Clube", "Grêmio Foot-Ball Porto Alegrense", "Sport Club do Recife", "A"));
        questoes.add(criarQuestao(
                "O chute passou por cima do goleiro e acertou a barra que liga as duas traves. Onde a bola bateu?",
                "Na bandeirinha", "No alambrado", "Na rede", "Na linha de meta", "No travessão", "E"));
        questoes.add(criarQuestao(
                "Em qual destes campeonatos você pode ver Brasil e Argentina jogando um contra o outro?",
                "Copa do Brasil", "Copa Libertadores", "Liga dos Campeões da UEFA", "Copa do Mundo da FIFA", "Campeonato Brasileiro", "D"));
        return questoes;
    }
}

