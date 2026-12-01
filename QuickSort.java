public class QuickSort {

    /**
     * Ordena a lista de tarefas in-place por prioridade (da maior para a menor: 5 -> 1).
     */
    public static void ordenar(ListaTarefas lista) {
        if (lista == null || lista.getTamanho() <= 1) {
            return;
        }
        quickSort(lista, 0, lista.getTamanho() - 1);
    }

    private static void quickSort(ListaTarefas lista, int inicio, int fim) {
        if (inicio < fim) {
            int indicePivo = particionar(lista, inicio, fim);
            quickSort(lista, inicio, indicePivo - 1);
            quickSort(lista, indicePivo + 1, fim);
        }
    }

    /**
     * Particionamento de Lomuto: posiciona tarefas de maior ou igual prioridade
     * à esquerda do pivô.
     */
    private static int particionar(ListaTarefas lista, int inicio, int fim) {
        Tarefa pivo = lista.obter(fim);
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if (compararPorPrioridade(lista.obter(j), pivo) <= 0) {
                i++;
                trocar(lista, i, j);
            }
        }

        trocar(lista, i + 1, fim);
        return i + 1;
    }

    private static void trocar(ListaTarefas lista, int i, int j) {
        if (i != j) {
            Tarefa temp = lista.obter(i);
            lista.atualizar(i, lista.obter(j));
            lista.atualizar(j, temp);
        }
    }

    /**
     * Compara duas tarefas pela prioridade (ordem decrescente: maior prioridade primeiro).
     */
    private static int compararPorPrioridade(Tarefa t1, Tarefa t2) {
        return Integer.compare(t2.getPrioridade(), t1.getPrioridade());
    }
}