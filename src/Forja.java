import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.InputMismatchException;
import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

///
public class Forja {
    static Random dado = new Random();

    static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);


        System.out.println("Seja Bem-Vindo à Taverna");
        System.out.println("====== Maré Negra ======");

        System.out.println("Além do horizonte negro, reinos caem, bestas ancestrais despertam e os mortos se recusam a permanecer sob o mar.");
        System.out.println("Mais além de um imenso mar, um nome sempre ecoa... ");
        System.out.print("Qual é seu nome, marujo... ou devo dizer Capitão?: ");
        String nomeCapitao = teclado.nextLine();

        System.out.println("Certo, " + nomeCapitao + ".");

        // atributos
        int vida = 20;
        int ouro = 50;
        int astucia = 3;
        int nivel = 1;
        int experiencia = 0;
        String classe = "Trapaceiro dos Mares";
        String senhapirata = "mare negra";
        ArrayList<String> bau = new ArrayList<>();
        bau.add("Pistola de balas molhadas");
        bau.add("mapa rasgado");
        bau.add("Moeda amaldiçoada");

        System.out.println("Narrador: Certo, marujo, pegue o escovão e vá logo se esgueirando. Limpe esse convés, seu marujo de merda!");
        System.out.println("====== Ficha do Marujo " + nomeCapitao + " ======");
        System.out.println("Nome    : " + nomeCapitao);
        System.out.println("Classe  : " + classe);
        System.out.println("Vida    : " + vida);
        System.out.println("Ouro    : " + ouro);
        System.out.println("Astúcia : " + astucia);
        System.out.println("=======================================");

        System.out.println();

        System.out.println("A porta da taverna range. O cheiro de rum e pólvora toma o ar.");
        System.out.println("Piratas cochicham nos cantos. Alguém olha para você... e desvia o olhar.");

        System.out.println();
        int escolha = 0;

        HashMap<String, Integer> loja = new HashMap<>();
        loja.put("poção de cura", 25);
        loja.put("elixir do marinheiro", 25);
        loja.put("hidromel", 15);
        Pirata anne = new Pirata("Anne", 3, 40);
        Pirata barba = new Pirata("BarbaCinza", 5, 80);

        File save = new File("mare-negra-save.txt");
        if (save.exists()) {
            System.out.println("Narrador : Há um diario de bordo na mesa. Continua a Viagem (s/n) : ");
            String resposta = teclado.next();

            if (resposta.equals("s")) {
                try {
                    Scanner leitor = new Scanner(save);
                    nomeCapitao = leitor.nextLine();
                    vida = Integer.parseInt(leitor.nextLine());
                    ouro = Integer.parseInt(leitor.nextLine());
                    int quantos = Integer.parseInt(leitor.nextLine());
                    bau.clear();
                    for (int i = 0; i < quantos; i++) {
                        bau.add(leitor.nextLine());
                    }
                    leitor.close();
                    System.out.println("Narrador : Bem vindo de volta " + nomeCapitao + ". Vida : " + vida + " | Ouro : " + ouro);
                } catch (FileNotFoundException e) {
                    System.out.println("Narrador : O diário sumiu. Um novo marujo começa.");
                }
            }
        }

        while (escolha != 4) {
            System.out.println("O que você faz, marujo " + nomeCapitao + "?");
            System.out.println("1) Pedir um rum (5 de ouro)");
            System.out.println("2) Falar com o taverneiro");
            System.out.println("3) Ver o quadro de missões");
            System.out.println("4) Zarpar");
            System.out.println("5) Desafiar o Kraken (chefe)");
            System.out.println("6) Abrir o baú");
            System.out.println("7) Loja.");
            System.out.println("8) Fazenda do Espantalho");
            System.out.println("9) Mesas de queda de braço");
            System.out.println("10) O trono do Rei sem Construtor");
            System.out.println("11) Salvar o diário de bordo");
            System.out.println("12) O Portão do Vulcão");
            System.out.println("13) O Mercador de Relíquias");
            System.out.println("14) O Ninho do Dragão");
            System.out.print("Escolha: ");
            try {
                escolha = teclado.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Taverneiro: Fala dineiro marujo. Aqui so se pede com numero.");
                teclado.nextLine();
                escolha = 0;
            }

            switch (escolha) {
                case 1 -> {
                    System.out.println("O taverneiro bate uma caneca na mesa.");
                    System.out.println("— Rum é para quem tem ouro, marujo. Está longe das suas bandas.");
                    if (vida >= 100) {
                        System.out.println("Taverneiro : Você já está inteiro, marujo. Guarde o ouro.");
                    } else if (ouro >= 100) {
                        ouro = ouro - 5;
                        vida = vida + 5;
                        if (vida > 100) {
                            vida = 100;
                        }
                        System.out.println("Narrador: Ao beber uma caneca de rum, sua vida aumenta em 5.");
                        System.out.println("====== Atributos Atualizados ======");
                        System.out.println("Ouro : " + ouro);
                        System.out.println("Vida : " + vida);
                    }
                }
                case 2 -> {
                    System.out.println("O Taverneiro te encara: - Qual a Senha, forasteiro?");
                    System.out.print("Senha: ");
                    teclado.nextLine();
                    String tentativa = teclado.nextLine().trim();
                    if (tentativa.toLowerCase().contains(senhapirata)) {
                        System.out.println("O taverneiro se aproxima e sussurra:");
                        System.out.println("— Os Corsários da Realeza chegaram ao porto. Estão caçando gente como você...");
                        System.out.println();
                        System.out.println("O que você faz?");
                        System.out.println("1) O que os corsários fazem por aqui?");
                        System.out.println("2) Por que eles estão atrás de piratas?");
                        System.out.println("3) Voltar.");
                        System.out.print("Narrador: O que você pergunta, marujo? ");
                        int taverneiro = teclado.nextInt();
                        switch (taverneiro) {
                            case 1 -> {
                                System.out.println("— Como assim você não sabe? Os corsários estão à procura de qualquer um que tenha traços de pirata, ou tenha envolvimento com um... ou que seja um. Calma, você não é um pirata, né? Olha, vá embora antes que eles venham, ou vão te levar!");
                                System.out.println("Narrador: O taverneiro se esconde embaixo do balcão.");

                            }
                            case 2 -> {
                                System.out.println("— Desde que os piratas começaram a saquear os sete mares e as embarcações da Realeza, nunca mais se teve paz no mar.");

                            }
                            case 3 -> {
                                System.out.println("Narrador: Você olha para os lados, para ver se não há corsários por perto.");
                            }
                            default -> {
                                System.out.println("Narrador: Não existe esse número!");
                            }
                        }

                    } else {
                        System.out.println(" Taverneiro : - Nunca te vi. Bebe teu rum e some daqui.");
                    }

                }

                case 3 -> {
                    System.out.println("=== QUADRO DE MISSÕES ===");
                    System.out.println("O taverneiro aponta para um velho quadro de madeira.");
                    System.out.println("Pregados nele, existem três pergaminhos manchados de sangue.");
                    System.out.println();

                    System.out.println("1) O Cemitério dos Navios");
                    System.out.println("    Navios desaparecidos repousam em águas amaldiçoadas.");
                    System.out.println("    Dizem que seus antigos tripulantes ainda protegem");
                    System.out.println("    os tesouros que levaram consigo.");
                    System.out.println("    Recompensa: 30 moedas de ouro");
                    System.out.println();

                    System.out.println("2) A Fortaleza Abandonada");
                    System.out.println("    Uma antiga fortaleza permanece de pé em uma ilha esquecida.");
                    System.out.println("    Soldados mortos vagam por seus corredores,");
                    System.out.println("    guardando algo que deveria permanecer enterrado.");
                    System.out.println("    Recompensa: 50 moedas de ouro");
                    System.out.println();

                    System.out.println("3) O Kraken do Mar Negro");
                    System.out.println("    Pescadores juram ter visto tentáculos emergindo");
                    System.out.println("    das profundezas próximas ao litoral.");
                    System.out.println("    Navios inteiros desapareceram sem deixar rastros.");
                    System.out.println("    Recompensa: 100 moedas de ouro");
                    System.out.println();

                    System.out.println("4) Voltar à taverna");

                    System.out.println("Narrador: Algumas aventuras terminam em ouro.");
                    System.out.println("Narrador: Outras terminam no fundo do mar.");
                    System.out.print("Narrador: Onde deseja atracar seu barquinho, marujo? ");
                    int missao = teclado.nextInt();
                    switch (missao) {
                        case 1 -> {
                            if (nivel >= 1) {
                                System.out.println(" Narrador: voce Aceito o Contrato do Cemitério de Navios!");
                                System.out.println(" Perigo : baixo | Recompensa : 30 de Ouro ");

                            } else {
                                System.out.println(" Taverneiro - voce ainda nao esta preparado, marujo!");
                            }
                        }
                        case 2 -> {
                            if (nivel >= 2) {
                                System.out.println(" Narrador: Voce Aceito o Contrato do A Fortaleza Abandonada");
                                System.out.println(" Perigo : Alto | Recompensa: 50 de ouro ");
                            } else {
                                System.out.println(" Taverneiro - voce ainda nao esta preparado, marujo!");
                            }

                        }
                        case 3 -> {
                            if (nivel >= 5) {
                                System.out.println(" Narrador : Voce Aceito o Contrato do O Kraken do Mar Negro");
                                System.out.println(" Perigo: Mortal | Recompensa: 100 de ouro");
                            } else {
                                System.out.println(" Taverneiro - voce ainda nao esta preparado, marujo!");
                            }

                        }
                        case 4 -> {
                            System.out.println("Narrador: Você retorna à taverna!");
                        }
                        default -> {
                            System.out.println("Narrador: Não existe esse número!");
                        }
                    }
                }
                case 4 -> {
                    System.out.println("=== PARTIDA ===");
                    System.out.println("O taverneiro interrompe o que estava fazendo.");
                    System.out.println("Taverneiro: Vai zarpar, marujo?");
                    System.out.println();
                    System.out.println("O vento sopra contra as janelas da taverna.");
                    System.out.println("Do lado de fora, as ondas castigam o porto.");
                    System.out.println();
                    System.out.println("Narrador: Você atravessa a porta da taverna.");
                    System.out.println("Narrador: O cheiro de sal invade seus pulmões.");
                    System.out.println("Narrador: Sua embarcação aguarda no cais.");
                    System.out.println();
                    System.out.println("Narrador: Além do horizonte negro,");
                    System.out.println("Narrador: reinos caem, bestas ancestrais despertam");
                    System.out.println("Narrador: e os mortos se recusam a permanecer sob o mar.");
                    System.out.println();
                    System.out.println("Narrador: Sua primeira viagem começa.");

                    System.out.println();


                    // d6: rola UMA vez e mostra SÓ o evento que caiu
                    int mar = rolarDado(6);
                    System.out.println(" O mar decide (d6): " + mar);
                    switch (mar) {
                        case 1 -> System.out.println("Narrador: Uma tempestade se aproxima...");
                        case 2 -> System.out.println("Narrador: Uma névoa toma conta do mar.");
                        case 3 -> System.out.println("Narrador: Dizem que um navio fantasma ronda por essas águas.");
                        case 4 -> System.out.println("Narrador: O mar está para peixe hoje, marujo. Aproveite.");
                        case 5 -> System.out.println("Narrador: As gaivotas estão chegando. Há terra próxima.");
                        case 6 ->
                                System.out.println("Narrador: Uma criatura observa todos os navios desse mar. Tome cuidado, marujo!");
                    }
                }
                case 5 -> {
                    int vidakraken = 30;
                    int defesakraken = 15;
                    int bonusconhecimento = 7;
                    System.out.println(" Narrador : A aguas borbulham... tentaculos emergem do mar!");
                    System.out.println(" o KRAKEN DA DIVISÂO INTEIRA aparece, Vida: " + vidakraken);

                    while (vida > 0 && vidakraken > 0) {
                        int resultadodD20 = rolarDado(20); //d20
                        if (resultadodD20 + bonusconhecimento >= 15) {
                            System.out.println(" Narrador : Critico Você tirou " + resultadodD20 + " na Rolagem ");
                            System.out.print("Narrador : Role um D8 para atacar o kraken");
                            int resultadoD8 = rolarDado(8); //d8
                            System.out.println(" Rolagem D8 : " + resultadoD8);
                            System.out.println(" narrador : Você ataca com uma pistola com balas molhadas pois sua arma caiu no chao de nervoso ao ver o tamanho do MONSTRO que esta a sua frente, voce tira :" + resultadoD8);
                            vidakraken = vidakraken - resultadoD8;
                            System.out.println(" Narrado : Vida Do kraken : " + vidakraken);
                        } else {
                            System.out.println(" Narrador : Você errou! ");
                        }
                        System.out.println(" Sua vida: " + vida + " |  Kraken: " + vidakraken);
                        System.out.println();

                        if (vidakraken > 0) {
                            int ataqueKraken = rolarDado(20);
                            if (ataqueKraken >= 10) {
                                int danoKraken = rolarDado(6);
                                vida = vida - danoKraken;
                                System.out.println(" Narrador : O Kraken vai te atacar !");
                                System.out.println("Narrador:  O Kraken te acertou com um tentáculo! Dano: " + danoKraken);
                            } else {
                                System.out.println("Narrador: Você se joga no convés e o tentáculo passa raspando! ");
                            }
                        }
                    }
                    if (vidakraken <= 0) {
                        System.out.println(" Narrador : voce conseguiu Matar o kraken , ele se afunda nas profundezes ! Vitoria! ");
                        System.out.println(" ====== reconpensas ======");
                        System.out.println();

                        int ourokraken = 100;
                        int experienciakraken = 50;

                        System.out.println(" Ouro : + 100");
                        System.out.println(" Experienca: + 50 ");
                        ouro = ouro + ourokraken;
                        experiencia = experiencia + experienciakraken;
                        System.out.println("Total De Ouro :" + ouro);
                        System.out.println(" Total de Experiencia:" + experiencia);
                        if (!bau.contains("Tentaculo do Kraken")) {
                            bau.add("Tentaculo do Kraken");
                            System.out.println(" Narrador : Você arranca um tentaculo como trofeu. ele ainda se mexe...");
                        }
                    } else {
                        System.out.println();
                        System.out.println("Narrador: Um tentáculo se enrola na sua perna...");
                        System.out.println("Narrador: Você tenta alcançar a pistola, mas ela escorrega pelo convés molhado.");
                        System.out.println("Narrador: O Kraken te arrasta para baixo. A água fria invade seus pulmões.");
                        System.out.println("Narrador: Lá no fundo, entre ossos e navios naufragados, olhos sem vida te encaram...");
                        System.out.println("Narrador: Os mortos se recusam a permanecer sob o mar. E agora, você é um deles.");
                        System.out.println();
                        System.out.println(" ====== FIM DE JOGO ====== ");
                        System.out.println("Narrador: 7 dividido por 2 é 3, marujo. O Kraken nunca esquece.");
                        escolha = 4;

                    }


                }
                case 6 -> {
                    System.out.println("Narrador : Você abre o velho baú. As dobradiças rangem...");
                    mostrarBau(bau);
                }


                case 7 -> {
                    System.out.println("======= Loja =======");
                    System.out.println();
                    System.out.println(" === Items ===");
                    System.out.println("poção de cura : " + loja.get("Poção de Cura"));
                    System.out.println("Recupera 15% de sua vida total.");

                    System.out.println("--------------------------------------------");
                    System.out.println("elixir do marinheiro : " + loja.get("elixir do marinheiro"));
                    System.out.println("Recupera 10 pontos de resistência.");

                    System.out.println("--------------------------------------------");
                    System.out.println("hidromel : " + loja.get("hidromel"));
                    System.out.println("Recupera 10 pontos de vida.");

                    System.out.println();
                    System.out.print("Oque Gostaria de comprar?");
                    teclado.nextLine();
                    String comprar = teclado.nextLine().toLowerCase().trim();

                    if (!loja.containsKey(comprar)) {
                        System.out.println("Taverneiro : Nao vendo isso marujo.");


                    } else if (ouro < loja.get(comprar)) {
                        System.out.println("Taverneiro : Ouro insuficiente marujo.");
                    } else {
                        ouro = ouro - loja.get(comprar);
                        if (!bau.contains(comprar)) {
                            bau.add(comprar);
                        }
                        System.out.println("=== Você comprou :" + comprar + "===");
                        System.out.println("Ouro : " + ouro);
                        System.out.println();
                        System.out.println("Foi adicionao ao bau novo item ");
                        System.out.println("====== Bau ======");
                        mostrarBau(bau);
                    }
                }
                case 8 -> {
                    if (!bau.contains("Tentaculo do Kraken")) {
                        System.out.println("Narrador : Um corvo pousa no seu ombro e ri.");
                        System.out.println("Corvo : Volte quando tiver vencido o mar, marujo.");
                    } else {
                        System.out.println("Narrador : O caminho até a fazenda é de lama e silêncio. Nenhum grilo. Nenhum vento.");
                        System.out.println("Narrador : O milho é alto demais, cinza demais. Ele se move, mas não há vento.");
                        System.out.println("Narrador : No centro do campo, pregado numa cruz de mastro, está ELE.");
                        System.out.println("Narrador : O Espantalho. Costurado com velas de navios afundados. Uma âncora como foice.");
                        System.out.println("Narrador : A cabeça de saco gira devagar. Os botões no lugar dos olhos param em você.");
                        System.out.println("Espantalho : Mais um marujo que derrotou o Kraken... e achou que o mar era o pior lugar.");
                        System.out.println("Espantalho : Aqui, pirata, tudo começa do ZERO. Até a sua vida.");
                        System.out.println("Narrador : Ele levanta um braço de palha. O céu escurece. São corvos. Três deles.");

                        ArrayList<String> corvos = new ArrayList<>();
                        corvos.add("Bico");
                        corvos.add("Pena");
                        corvos.add("Garra");

                        // O LIVRO: nome do corvo -> como ele morre
                        HashMap<String, String> morteCorvo = new HashMap<>();
                        morteCorvo.put("Bico", "Narrador : Bico, o batedor, gira no ar e cai no milho com um grasnado rouco.");
                        morteCorvo.put("Pena", "Narrador : Pena tenta fugir alto demais. Sua lâmina a alcança. Penas negras chovem.");
                        morteCorvo.put("Garra", "Narrador : Garra, o maior, mergulha em você. Você o derruba com a bota. O Espantalho grita.");

                        // O ARMÁRIO: 3 frases de bicada (tamanho fixo, nunca muda)
                        String[] bicadas = {
                                "Narrador : Os corvos rasgam seu ombro com bicos de ferro.",
                                "Narrador : Um corvo arranca um pedaço do seu chapéu. E da sua orelha.",
                                "Narrador : Asas negras cobrem sua visão. Você sente garras no rosto."
                        };

                        int vidaEspantalho = 35;
                        boolean furia = false;
                        int bonusConhecimentoEspantalho = 5;
                        while (vida > 0 && vidaEspantalho > 0) {
                            if (corvos.size() > 0) {
                                int ataque = rolarDado(20);
                                System.out.println();
                                System.out.println(" Narrador : Role um D20 contra o corvo " + corvos.get(0) + " (precisa de 12)");
                                System.out.println(" Rolagem D20 : " + ataque);
                                if (ataque >= 12) {
                                    String corvoDaVez = corvos.get(0);
                                    System.out.println(morteCorvo.get(corvoDaVez));

                                    corvos.remove(0);

                                    if (corvos.size() == 0) {
                                        System.out.println(" Narrador : O último corvo cai. Silêncio.");
                                        System.out.println("Narrador : O Espantalho arranca-se da cruz. Os pregos estalam como tiros.");
                                        System.out.println("Espantalho : Você matou meus filhos...");
                                        System.out.println("Espantalho : Agora eu vou contar a SUA vida. Do zero.");
                                        System.out.println("Narrador : A foice de âncora raspa na terra. Faíscas. Ele vem.");
                                    }


                                } else {
                                    int bicada = rolarDado(4);
                                    vida = vida - bicada;
                                    System.out.println(bicadas[rolarDado(3) - 1]);
                                    System.out.println(" Rolagem D4 dos corvos : " + bicada);
                                    System.out.println(" Sua vida: " + vida + " |  Corvos restantes: " + corvos.size());

                                }
                            } else {
                                int golpe = rolarDado(20);
                                System.out.println();
                                System.out.println(" Narrador : Role um D20 para atacar o Espantalho (" + golpe + " + " + bonusConhecimentoEspantalho + " de bônus, precisa de 15)");
                                System.out.println(" Rolagem D20 : " + golpe + "  →  total " + (golpe + bonusConhecimentoEspantalho));
                                if (golpe + bonusConhecimentoEspantalho >= 15) {
                                    int resultadoD8 = rolarDado(8);
                                    System.out.println(" Narrador : Role um D8 de dano");
                                    System.out.println(" Rolagem D8 : " + resultadoD8);
                                    vidaEspantalho = vidaEspantalho - resultadoD8;
                                    System.out.println(" Narrador : Você corta a palha!");

                                } else {
                                    System.out.println(" Narrador : Você errou o golpe! ");
                                }
                                System.out.println(" Sua vida: " + vida + " |  Espantalho: " + vidaEspantalho);
                                // ATO 4: ele entra em fúria? (uma vez só)
                                if (!furia && vidaEspantalho <= 10 && vidaEspantalho > 0) {
                                    furia = true;           // levanta a bandeira
                                    System.out.println("Narrador : O coração de alga no peito do Espantalho brilha verde. Ele ruge.");
                                    System.out.println("Espantalho : O MAR ME DEU ESTE CORAÇÃO! E O MAR NÃO PERDE!");
                                    System.out.println("Narrador : A palha dele pega fogo, mas ele não queima. Ele ri.");
                                }

                                if (vidaEspantalho > 0) {
                                    int chance;
                                    int dano;
                                    if (furia) {
                                        chance = 6;
                                        dano = rolarDado(8);

                                    } else {
                                        chance = 10;
                                        dano = rolarDado(6);

                                    }
                                    int ataqueEspantalho = rolarDado(20);
                                    System.out.println(" Narrador : O Espantalho vai te atacar! Ele rola D20 : " + ataqueEspantalho + " (precisa de mais que " + chance + ")");
                                    if (ataqueEspantalho > chance) {
                                        vida = vida - dano;
                                        if (furia) {
                                            System.out.println(" Narrador : A foice em chamas rasga seu peito! Dano (D8) : " + dano);
                                        } else {
                                            System.out.println(" Narrador : O Espantalho te acerta com a foice! Dano (D6) : " + dano);
                                        }
                                        System.out.println(" Sua vida: " + vida + " |  Espantalho: " + vidaEspantalho);
                                    } else {
                                        System.out.println(" Narrador : Você se joga no milho e a foice passa raspando!");
                                    }
                                }
                            }
                        }
                        if (vida > 0) {
                            System.out.println("Narrador : Você crava a lâmina no coração de alga. Ele estoura como uma bolha de maré.");
                            System.out.println("Espantalho : Você... sabe... contar...");
                            System.out.println("Narrador : O Espantalho desaba. A palha vira cinza. O milho cinza volta a ser verde.");
                            System.out.println("Narrador : No chão, sobra só um punhado de palha, ainda morna. Você guarda.");
                            System.out.println("Narrador : Ao longe, um sino toca no Reino dos Objetos. Alguém sabe que você está chegando.");

                            ouro = ouro + 80;
                            experiencia = experiencia + 40;
                            if (!bau.contains("Palha do Espantalho")) {
                                bau.add("Palha do Espantalho");
                            }
                            System.out.println("====== Recompensa ======");
                            System.out.println("Ouro : " + ouro);
                            System.out.println("Experiência : " + experiencia);

                        } else {
                            System.out.println("Narrador : Sua vida chega a zero. Ele tinha razão: tudo começa do zero.");
                            System.out.println("Narrador : Os corvos pousam em você. O Espantalho volta para a cruz.");
                            System.out.println("Narrador : Amanhã, haverá um espantalho novo no campo. Ele terá o seu chapéu.");
                            escolha = 4;
                        }
                    }
                }// ← fecha o case 8
                case 9 -> {
                    System.out.println("Narrador : Duas mesas de queda de braço. Quem você desafia?");
                    System.out.print("1) ");
                    anne.apresentar();
                    System.out.print("2) ");
                    barba.apresentar();
                    System.out.print("Escolha: ");
                    int desafio = teclado.nextInt();

                    Pirata rival = null;
                    if (desafio == 1) {
                        rival = anne;
                    } else if (desafio == 2) {
                        rival = barba;
                    } else {
                        System.out.println("Narrador : Não tem ninguém nessa mesa, marujo.");
                    }
                    if (rival != null) {

                        System.out.println(rival.getNome() + " : Dizem que você matou um Kraken. Duvido. 10 moedas.");

                        if (ouro < 10) {
                            System.out.println(rival.getNome() + " : Sem ouro? Volte quando for gente.");
                        } else {
                            int seuBraco = rolarDado(20) + 2;
                            int bracoRival = rolarDado(20) + rival.getForca();

                            System.out.println("Narrador : Você rola " + seuBraco + ". " + rival.getNome() + " rola " + bracoRival + ".");

                            if (seuBraco > bracoRival) {
                                System.out.println("Narrador : A mão de " + rival.getNome() + " bate na mesa. A taverna explode em gritos!");
                                try {
                                    rival.pagar(10);
                                    ouro = ouro + 10;
                                } catch (OuroInsuficienteException e) {
                                    System.out.println(rival.getNome() + " : " + e.getMessage());
                                }
                            } else {
                                System.out.println("Narrador : " + rival.getNome() + " sorri enquanto seu braço afunda na madeira.");
                                ouro = ouro - 10;
                                rival.receber(10);
                            }

                            rival.apresentar();
                            System.out.println("Seu ouro: " + ouro);
                        }
                    }
                }// aqui fehca o case 9

                    case 10 -> {
                        if (!bau.contains("Palha do Espantalho")) {
                            System.out.println("Narrador : Os portões do Reino não abrem para quem não venceu o campo.");
                        } else {
                            System.out.println("Narrador : Na entrada, uma espada cravada na pedra. Na lâmina: new.");
                            System.out.println("Narrador : Uma coroa flutua sobre o trono vazio. Não há ninguém embaixo.");
                            System.out.println("Rei : Mais uma instância sem forma. Guardas!");

                            ArrayList<Monstro> corte = new ArrayList<>();
                            corte.add(new Guarda("Guarda de Lata", 10));
                            corte.add(new Estatua("Estátua Viva", 15));
                            corte.add(new Rei("Rei sem Construtor", 25));

                            while (vida > 0 && corte.size() > 0) {
                                // 1. VOCÊ ataca o primeiro da fila
                                Monstro alvo = corte.get(0);
                                int golpe = rolarDado(20) + 3;
                                System.out.println("Narrador : Você ataca " + alvo.nome + ". D20 + 3: " + golpe);

                                if (golpe >= 12) {
                                    alvo.apanhar(rolarDado(8) + 4);
                                    if (!alvo.estaVivo()) {
                                        System.out.println("Narrador : " + alvo.nome + " desmorona!");
                                        corte.remove(0);
                                    }
                                } else {
                                    System.out.println("Narrador : Você erra.");
                                }

                                // 2. TODA a corte ataca você, cada um do seu jeito
                                for (int i = 0; i < corte.size(); i++) {
                                    vida = vida - corte.get(i).atacar();
                                }
                                System.out.println("Sua vida: " + vida);
                            }

                            if (vida > 0) {
                                System.out.println("Narrador : A coroa cai no chão. Embaixo dela, nunca houve ninguém.");
                                ouro = ouro + 120;
                                bau.add("Coroa sem Dono");
                                System.out.println("Narrador : +120 de ouro. A Coroa sem Dono foi para o baú.");
                            } else {
                                System.out.println("Rei : Mais uma estátua para o jardim.");
                                escolha = 4;
                            }
                        }
                    } // fim do case 10
                    case 11 -> {
                        try {
                            FileWriter arquivo = new FileWriter("mare-negra-save.txt");
                            arquivo.write(nomeCapitao + "\n");
                            arquivo.write(vida + "\n");
                            arquivo.write(ouro + "\n");
                            arquivo.write(bau.size() + "\n");
                            for (int i = 0; i < bau.size(); i++) {
                                arquivo.write(bau.get(i) + "\n");
                            }
                            arquivo.close();
                            System.out.println("Narrador : Você molha a pena e escreve tudo no diário de bordo.");
                        } catch (IOException e) {
                            System.out.println("Narrador : A tinta borrou. Não deu para salvar.");
                        } finally {
                            System.out.println("Narrador : O diário volta para a gaveta.");
                        }
                        enviarParaNuvem(nomeCapitao, vida, ouro, bau);
                    } // fim do case 11
                    case 12 -> {

                        boolean temChave = false;
                        try {
                            Scanner chave = new Scanner(new File("chave-do-vulcao.txt"));
                            String palavra = chave.nextLine();
                            chave.close();
                            if (palavra.equals("fogo")) {
                                temChave = true;
                            }
                        } catch (FileNotFoundException e) {
                            System.out.println("Narrador : O portão não abre sem a chave do vulcão.");
                        } finally {
                            System.out.println("Narrador : As cinzas assentam.");
                        }

                        if (temChave) {
                            Sentinela sentinela = new Sentinela(30);
                            System.out.println("Narrador : A armadura vazia se levanta. Brasas escorrem pelas juntas.");

                            while (vida > 0 && sentinela.getVida() > 0) {
                                System.out.println("1) Corte rápido (D6)  2) Estocada (D10)  3) Golpe pesado (D8 + 4)");
                                int golpe = 0;
                                try {
                                    golpe = teclado.nextInt();
                                } catch (InputMismatchException e) {
                                    teclado.next();
                                    System.out.println("Narrador : A Sentinela ri. Isso não é um golpe.");
                                }

                                int dano = 0;
                                if (golpe == 1) dano = rolarDado(6);
                                else if (golpe == 2) dano = rolarDado(10);
                                else if (golpe == 3) dano = rolarDado(8) + 4;

                                if (dano > 0) {
                                    try {
                                        sentinela.receberGolpe(dano);
                                        System.out.println("Narrador : Seu golpe de " + dano + " racha a armadura! Sentinela : " + sentinela.getVida());
                                    } catch (EscudoDeCinzasException e) {
                                        System.out.println("Sentinela : " + e.getMessage());
                                    }
                                }

                                if (sentinela.getVida() > 0) {
                                    int ataque = sentinela.atacar();
                                    vida = vida - ataque;
                                    System.out.println("Narrador : A Sentinela golpeia com um punho de brasa! Dano : " + ataque + " | Sua vida : " + vida);
                                }
                            }

                            if (vida > 0) {
                                System.out.println("Narrador : A armadura desmorona em cinzas. Uma escama quente fica no chão.");
                                bau.add("Escama de Cinza");
                            } else {
                                System.out.println("Narrador : Você cai nas cinzas. O portão se fecha.");
                            }
                        }
                    } // fim do case 12

                    case 13 -> {
                        ArrayList<Reliquia> banca = new ArrayList<>();

                        try {
                            Scanner leitor = new Scanner(new File("mercado.txt"));
                            while (leitor.hasNextLine()) {
                                String linha = leitor.nextLine();
                                String[] partes = linha.split(";");
                                String nome = partes[0];
                                int preco = Integer.parseInt(partes[1]);
                                banca.add(new Reliquia(nome, preco));
                            }
                            leitor.close();
                        } catch (FileNotFoundException e) {
                            System.out.println("Mercador : A banca está vazia hoje.");
                        }

                        if (banca.size() > 0) {
                            System.out.println("Mercador : Relíquias de todos os mares. Escolha com cuidado.");
                            for (int i = 0; i < banca.size(); i++) {
                                Reliquia r = banca.get(i);
                                System.out.println((i + 1) + ") " + r.getNome() + " - " + r.getPreco() + " de ouro");
                            }


                            int escolhas = 0;
                            try {
                                escolhas = teclado.nextInt();
                            } catch (InputMismatchException e) {
                                teclado.nextLine();
                                System.out.println("Mercador : Ha! Isso nem é número.");
                            }

                            if (escolhas != 0) {
                                if (escolhas < 1 || escolhas > banca.size()) {
                                    System.out.println("Mercador : Essa relíquia não está na minha banca.");
                                } else {
                                    Reliquia escolhida = banca.get(escolhas - 1);
                                    Mercador mercador = new Mercador();
                                    try {
                                        mercador.vender(escolhida, ouro);

                                        ouro = ouro - escolhida.getPreco();
                                        bau.add(escolhida.getNome());
                                        System.out.println("Mercador : Negócio fechado. " + escolhida.getNome() + " é sua. Ouro : " + ouro);
                                    } catch (OuroInsuficienteException e) {
                                        System.out.println("Mercador : " + e.getMessage());
                                    }
                                }
                            }
                        }
                    } // fim do case 13
                case 14 -> {
                    if (!bau.contains("Escama de Cinza")) {          // o troféu da Sentinela
                        System.out.println("Narrador : O ninho só se abre para quem venceu as cinzas.");
                    } else {
                        Dragao dragao = new Dragao(60);
                        System.out.println("Narrador : Algo sem forma se enrola no trono. Não tem nome. Não tem nada. É null.");

                        while (vida > 0 && dragao.getVida() > 0) {
                            System.out.println("1) Golpe de espada (D8 + 2)  2) Usar uma relíquia do baú");
                            int acao = 0;
                            try {
                                acao = teclado.nextInt();
                            } catch (InputMismatchException e) {
                                System.out.println("Dragão : Nem um golpe você sabe dar.");
                            }
                            teclado.nextLine();   // limpa o Enter (Dia 22)

                            int dano = 0;
                            if (acao == 1) {
                                dano = rolarDado(8) + 2;
                            } else if (acao == 2) {
                                System.out.print("Qual relíquia? ");
                                String busca = teclado.nextLine();

                                String achada = null;                    // o baú começa vazio
                                for (int i = 0; i < bau.size(); i++) {
                                    if (bau.get(i).equals(busca)) {
                                        achada = bau.get(i);
                                    }
                                }

                                if (achada != null) {                  // a armadura contra o Dragão
                                    bau.remove(achada);
                                    dano = rolarDado(10) + 6;
                                    System.out.println("Narrador : A " + achada + " brilha e se desfaz no golpe!");
                                } else {
                                    System.out.println("Dragão : Você procura no baú... e encontra eu. Nada.");
                                }
                            }

                            if (dano > 0) {
                                dragao.receberGolpe(dano);
                                System.out.println("Narrador : Golpe de " + dano + "! Dragão : " + dragao.getVida());
                            }

                            if (dragao.getVida() > 0) {
                                int ataque = dragao.atacar();
                                vida = vida - ataque;
                                System.out.println("Narrador : O vazio morde! Dano : " + ataque + " | Sua vida : " + vida);
                            }
                        }

                        if (vida > 0) {
                            System.out.println("Narrador : O Dragão se desfaz. No trono, só resta um nome: o seu.");
                            bau.add("Coração de Null");
                        } else {
                            System.out.println("Narrador : O vazio te engole. Mas um capitão sempre volta.");
                        }
                    }
                }
                }
            }
        }


        static int rolarDado ( int lado){
            return dado.nextInt(lado) + 1;
        }

        static void mostrarBau (ArrayList < String > itens) {
            System.out.println("====== O BAÚ DO CAPITÃO ======");
            for (int i = 0; i < itens.size(); i++) {
                System.out.println((i + 1) + ") " + itens.get(i));
            }
            System.out.println("==============================");
        }

        static void enviarParaNuvem (String nome,int vida, int ouro, ArrayList<String > bau){
            String itens = String.join(";", bau);

            String json = "{\"nome\":\"" + nome + "\","
                    + "\"vida\":" + vida + ","
                    + "\"ouro\":" + ouro + ","
                    + "\"bau\":\"" + itens + "\"}";

            try {
                HttpClient cliente = HttpClient.newHttpClient();

                HttpRequest pedido = HttpRequest.newBuilder()
                        .uri(URI.create("https://api-mare-negra.onrender.com/saves"))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(json))
                        .build();

                HttpResponse<String> resposta = cliente.send(pedido, HttpResponse.BodyHandlers.ofString());

                if (resposta.statusCode() == 200) {
                    System.out.println("Narrador : Os Corvos levaram o diario para a nuvem.");
                } else {
                    System.out.println("Narrador : O servidor recusou a carta (" + resposta.statusCode() + ")");
                }

            } catch (IOException | InterruptedException e) {
                System.out.println("Narrador : Os corvos correio nao voltaram ");
            }
        }
    }
