import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaTarefas listaTarefas = new ListaTarefas();
        int opcao;

        System.out.println("====================================================");
        System.out.println("   SISTEMA DE GERENCIAMENTO DE TAREFAS DOMÉSTICAS");
        System.out.println("====================================================");

        do {
            exibirMenuPrincipal();
            opcao = lerInteiro(scanner, "Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarNovaTarefa(scanner, listaTarefas);
                    break;
                case 2:
                    listarTarefasPorPrioridade(listaTarefas);
                    break;
                case 3:
                    removerTarefaConcluida(scanner, listaTarefas);
                    break;
                case 0:
                    System.out.println("\nEncerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("\n[Erro] Opção inválida! Digite um número entre 0 e 3.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n------------------- MENU PRINCIPAL -------------------");
        System.out.println("1 - Inserir nova tarefa");
        System.out.println("2 - Listar todas as tarefas");
        System.out.println("3 - Remover tarefa concluída");
        System.out.println("0 - Sair");
        System.out.println("------------------------------------------------------");
    }

    private static void cadastrarNovaTarefa(Scanner scanner, ListaTarefas listaTarefas) {
        System.out.println("\n--- CADASTRAR NOVA TAREFA ---");
        String nome = lerTextoNaoVazio(scanner, "Descrição/nome da tarefa: ");

        System.out.println("Níveis de prioridade:");
        System.out.println("  1 - Muito baixa");
        System.out.println("  2 - Baixa");
        System.out.println("  3 - Média");
        System.out.println("  4 - Alta");
        System.out.println("  5 - Muito alta");

        int prioridade;
        while (true) {
            prioridade = lerInteiro(scanner, "Informe a prioridade (1 a 5): ");
            if (prioridade >= 1 && prioridade <= 5) {
                break;
            }
            System.out.println("[Erro] Prioridade inválida! Informe um valor entre 1 e 5.");
        }

        Tarefa novaTarefa = new Tarefa(nome, prioridade);
        listaTarefas.inserir(novaTarefa);

        System.out.println("\n[Sucesso] Tarefa cadastrada!");
        System.out.println(novaTarefa);
    }

    private static void listarTarefasPorPrioridade(ListaTarefas listaTarefas) {
        if (!listaTarefas.estaVazia()) {
            QuickSort.ordenar(listaTarefas);
        }
        listaTarefas.listarTodas();
    }

    private static void removerTarefaConcluida(Scanner scanner, ListaTarefas listaTarefas) {
        if (listaTarefas.estaVazia()) {
            System.out.println("\n[Aviso] Não há tarefas cadastradas para remover.");
            return;
        }

        listarTarefasPorPrioridade(listaTarefas);
        int id = lerInteiro(scanner, "\nDigite o ID da tarefa concluída que deseja remover: ");

        Tarefa tarefaAlvo = listaTarefas.buscarPorId(id);
        if (tarefaAlvo != null && listaTarefas.removerPorId(id)) {
            System.out.println("\n[Sucesso] Tarefa \"" + tarefaAlvo.getNome() + "\" (ID " + id + ") concluída e removida!");
        } else {
            System.out.println("\n[Erro] Nenhuma tarefa encontrada com o ID " + id + ".");
        }
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("[Erro] Entrada inválida! Digite apenas números inteiros.");
            }
        }
    }

    private static String lerTextoNaoVazio(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("[Erro] Este campo não pode ficar em branco.");
        }
    }
}