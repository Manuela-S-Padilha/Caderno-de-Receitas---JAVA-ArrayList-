package catalogodedinossauros_array;

import java.util.ArrayList;
import java.util.Scanner;

public class CatalogoDeDinossauros_Array {

    public static Scanner input = new Scanner(System.in);
    public static final int OP_LISTAR = 0;
    public static final int OP_INCLUIR = 1;
    public static final int OP_ALTERAR = 2;
    public static final int OP_EXCLUIR = 3;
    public static final int OP_BUSCAR = 4;
    public static final int OP_ORDENAR = 5;
    public static final int OP_CALCULAR = 6;
    public static final int OP_CONTAR = 7;
    public static final int OP_QUIZ = 8;
    public static final int OP_SAIR = 9;

    public static void main(String[] args) {

        ArrayList<String> nomes = new ArrayList();
        ArrayList<String> tipos = new ArrayList();
        ArrayList<String> periodos = new ArrayList();

        int opcao;

        do {
            LimpaTela();
            opcao = Menu();
            switch (opcao) {
                case OP_INCLUIR:
                    incluir_dinossauro(nomes, tipos, periodos);
                    break;

                case OP_LISTAR:
                    listar_dinossauros(nomes, tipos, periodos);
                    Aguarde();
                    break;

                case OP_ALTERAR:
                    alterar_dinossauro(nomes, tipos, periodos);
                    break;

                case OP_EXCLUIR:
                    excluir_dinossauro(nomes, tipos, periodos);
                    break;

                case OP_BUSCAR:
                    buscar_dinossauro(nomes, tipos, periodos);
                    Aguarde();
                    break;

                case OP_ORDENAR:
                    ordenar_dinossauros(nomes, tipos, periodos);
                    break;

                case OP_CALCULAR:
                    calcular_anos_de_vida(nomes, periodos);
                    Aguarde();
                    break;

                case OP_CONTAR:
                    contar_dinossauros_por_periodo(periodos);
                    Aguarde();
                    break;

                case OP_QUIZ:
                    realizar_quiz();
                    Aguarde();
                    break;

                default:
                    System.out.println("OPCAO INVALIDA");
            }
        } while (opcao != OP_SAIR);

        input.close();
    }

    public static void LimpaTela() {
        for (int i = 1; i <= 25; i++) {
            System.out.println("");
        }
    }

    private static void Aguarde() {
        System.out.println("TECLE ALGO PARA CONTINUAR.");
        input.nextLine();
    }

    private static int Menu() {
        int opcao = 0;
        do {
            System.out.println("0 - Listar todos os dinossauros");
            System.out.println("1 - Incluir dinossauro");
            System.out.println("2 - Alterar dinossauro");
            System.out.println("3 - Excluir dinossauro");
            System.out.println("4 - Buscar dinossauro");
            System.out.println("5 - Ordenar dinossauros");
            System.out.println("6 - Calcular anos de vida de um dinossauro");
            System.out.println("7 - Contar dinossauros por periodo");
            System.out.println("8 - Iniciar quiz sobre dinossauros");
            System.out.println("9 - Sair");
            opcao = input.nextInt();
            input.nextLine(); // Consumir a nova linha

            if (opcao < 0 || opcao > 9) {
                System.out.println("OPCAO INVALIDA. DIGITE UM VALOR ENTRE 0 E 9.");
            }
        } while (opcao < 0 || opcao > 9);
        return opcao;
    }

    //INCLUIR
    private static void incluir_dinossauro(ArrayList<String> nomes, ArrayList<String> tipos, ArrayList<String> periodos) {
        System.out.println("DIGITE O NOME DO DINOSSAURO:");
        String nome = input.nextLine();

        System.out.println("DIGITE O TIPO DO DINOSSAURO (CARNIVORO, HERBIVORO, ONIVORO, ETC...):");
        String tipo = input.nextLine();

        System.out.println("DIGITE O PERIODO DO DINOSSAURO (TRIASSICO, JURASSICO OU CRETACEO):");
        String periodo = input.nextLine();

        nomes.add(nome);
        tipos.add(tipo);
        periodos.add(periodo);

        System.out.println("Dinossauro adicionado com sucesso!");
    }

    //LISTAR
    private static void listar_dinossauros(ArrayList<String> nomes, ArrayList<String> tipos, ArrayList<String> periodos) {
        System.out.println("LISTAGEM DOS DINOSSAUROS");
        if (nomes.isEmpty()) {  // Verifica se a lista de nomes está vazia
            System.out.println("Nenhum dinossauro no catalogo.");
        } else {
            for (int i = 0; i < nomes.size(); i++) {
                System.out.println(i + " - Nome: " + nomes.get(i) + ", Tipo: " + tipos.get(i) + ", Periodo: " + periodos.get(i));
            }
        }
    }

    //ALTERAR
    private static void alterar_dinossauro(ArrayList<String> nomes, ArrayList<String> tipos, ArrayList<String> periodos) {
        if (nomes.isEmpty()) {
            System.out.println("Lista vazia");
        } else {
            System.out.println("QUAL O INDICE DO DINOSSAURO A SER ALTERADO?");
            int indice = input.nextInt();
            input.nextLine(); // Consumir a nova linha

            if (indice < 0 || indice >= nomes.size()) {
                System.out.println("INDICE INVALIDO");
            } else {
                System.out.println("DIGITE O NOVO NOME DO DINOSSAURO:");
                String nome = input.nextLine();

                System.out.println("DIGITE O NOVO TIPO DO DINOSSAURO (CARNIVORO, HERBIVORO, ONIVORO, ETC...):");
                String tipo = input.nextLine();

                System.out.println("DIGITE O NOVO PERIODO DO DINOSSAURO (TRIASSICO, JURASSICO OU CRETACEO):");
                String periodo = input.nextLine();

                nomes.set(indice, nome); //substitui o nome por um novo
                tipos.set(indice, tipo);
                periodos.set(indice, periodo);

                System.out.println("Dinossauro alterado com sucesso!");
            }
        }
    }

    //EXCULIR
    private static void excluir_dinossauro(ArrayList<String> nomes, ArrayList<String> tipos, ArrayList<String> periodos) {
        if (nomes.isEmpty()) {
            System.out.println("Lista vazia");
        } else {
            System.out.println("QUAL O INDICE DO DINOSSAURO A SER EXCLUIDO?");
            int indice = input.nextInt();
            input.nextLine(); // Consumir a nova linha

            if (indice < 0 || indice > nomes.size()) {
                System.out.println("INDICE INVALIDO");
                Aguarde();
            } else {
                nomes.remove(indice);
                tipos.remove(indice);
                periodos.remove(indice);
                System.out.println("Dinossauro excluido com sucesso!");
            }
        }
    }

    //BUSCAR
    private static void buscar_dinossauro(ArrayList<String> nomes, ArrayList<String> tipos, ArrayList<String> periodos) {
        System.out.println("DIGITE O NOME DO DINOSSAURO PARA BUSCAR:");
        String nome = input.nextLine();
        int achei = -1;
        for (int i = 0; i < nomes.size(); i++) {
            if (nomes.get(i).equalsIgnoreCase(nome)) {
                achei = i;
                break;
            }
        }
        if (achei == -1) {
            System.out.println("DINOSSAURO NAO ENCONTRADO");
        } else {
            System.out.println("DINOSSAURO ENCONTRADO:");
            System.out.println("Nome: " + nomes.get(achei) + ", Tipo: " + tipos.get(achei) + ", Periodo: " + periodos.get(achei));
        }
    }

    //ORDENAR
    private static void ordenar_dinossauros(ArrayList<String> nomes, ArrayList<String> tipos, ArrayList<String> periodos) {
        for (int i = 0; i < nomes.size() - 1; i++) {
            for (int j = i + 1; j < nomes.size(); j++) {
                if (nomes.get(i).compareTo(nomes.get(j)) > 0) {
                    // Troca os dinossauros de lugar nas tres listas
                    String tempNome = nomes.get(i);
                    nomes.set(i, nomes.get(j));
                    nomes.set(j, tempNome);

                    String tempTipo = tipos.get(i);
                    tipos.set(i, tipos.get(j));
                    tipos.set(j, tempTipo);

                    String tempPeriodo = periodos.get(i);
                    periodos.set(i, periodos.get(j));
                    periodos.set(j, tempPeriodo);
                }
            }
        }
        System.out.println("Dinossauros ordenados com sucesso!");
    }

    //CALCULAR ANOS DE VIDA
    private static void calcular_anos_de_vida(ArrayList<String> nomes, ArrayList<String> periodos) {
        if (nomes.isEmpty()) {
            System.out.println("Lista vazia");
        } else {
            System.out.println("QUAL O INDICE DO DINOSSAURO PARA CALCULAR O ANOS DE VIDA?");
            int indice = input.nextInt();
            input.nextLine(); // Consumir a nova linha

            if (indice < 0 || indice >= nomes.size()) {
                System.out.println("INDICE INVALIDO");
            } else {
                String periodo = periodos.get(indice);
                int anosDeVida = 0;
                switch (periodo) {
                    case "triassico":
                        anosDeVida = 251 - 199;
                        break;
                    case "jurassico":
                        anosDeVida = 199 - 145;
                        break;
                    case "cretaceo":
                        anosDeVida = 145 - 66;
                        break;
                    default:
                        System.out.println("PERIODO INVALIDO");
                }
                System.out.println("O DINOSSAURO VIVEU POR APROXIMADAMENTE: " + anosDeVida + " MILHOES DE ANOS");
                System.out.println("------------------------------------------------------------");
            }
        }
    }

    //CONTAR DINOSSAUROS POR PERIODO
    private static void contar_dinossauros_por_periodo(ArrayList<String> periodos) {
        int cont_triassico = 0, cont_jurassico = 0, cont_cretaceo = 0;

        for (int i = 0; i < periodos.size(); i++) {
            String periodo = periodos.get(i); // Obtém o elemento da lista no índice i

            if (periodo.equalsIgnoreCase("triassico")) {
                cont_triassico++;
            } else if (periodo.equalsIgnoreCase("jurassico")) {
                cont_jurassico++;
            } else if (periodo.equalsIgnoreCase("cretaceo")) {
                cont_cretaceo++;
            }
        }

        // Exibe a contagem de dinossauros por período
        System.out.println("CONTAGEM DE DINOSSAUROS POR PERIODO:");
        System.out.println("triassico: " + cont_triassico);
        System.out.println("jurassico: " + cont_jurassico);
        System.out.println("cretaceo: " + cont_cretaceo);
    }

    private static void realizar_quiz() {
        String[] perguntas = {
            "Qual dinossauro tinha placas osseas ao longo das costas?",
            "Qual e o nome do periodo em que os dinossauros se extinguiram?",
            "Qual dinossauro tinha um pescoco longo e era um dos maiores herbivoros?",
            "Qual dinossauro e conhecido por ser o primeiro a ser identificado e nomeado?",
            "Qual dinossauro marinho gigante, com dentes afiados, era um dos predadores mais temidos?"
        };

        String[][] alternativas = {
            {"(a) Estegossauro", "(b) Espinossauro", "(c) Pterossauro", "(d) Iguanodon"},
            {"(a) Triassico", "(b) Jurassico", "(c) Cretaceo", "(d) Devoniano"},
            {"(a) Tiranossauro Rex", "(b) Brachiosauro", "(c) Velociraptor", "(d) Triceratops"},
            {"(a) Triceratops", "(b) Tiranossauro Rex", "(c) Estegossauro", "(d) Megalossauro"},
            {"(a) Mosassauro", "(b) Espinossauro", "(c) Plesiossauro", "(d) Megalodon"}
        };

        String[] respostas_corretas = {
            "a", // Estegossauro
            "c", // Cretaceo
            "b", // Brachiosauro
            "d", // Megalossauro
            "a" // Mosassauro
        };

        int pontos = 0;

        for (int i = 0; i < perguntas.length; i++) {
            System.out.println(perguntas[i]);
            for (String alternativa : alternativas[i]) {
                System.out.println(alternativa);
            }
            System.out.println("Digite sua resposta (a, b, c ou d): ");
            String resposta = input.nextLine();
            if (resposta.equalsIgnoreCase(respostas_corretas[i])) {
                System.out.println("Correto!");
                pontos++;
            } else {
                System.out.println("Incorreto! A resposta correta era: " + respostas_corretas[i]);
            }
        }
        System.out.println("Seu total de pontos no quiz: " + pontos + "/" + perguntas.length);
    }
}
