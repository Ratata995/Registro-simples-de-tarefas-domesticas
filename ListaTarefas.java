public class ListaTarefas {
    private static final int CAPACIDADE_INICIAL = 10;

    private Tarefa[] elementos;
    private int tamanho;

    public ListaTarefas() {
        this.elementos = new Tarefa[CAPACIDADE_INICIAL];
        this.tamanho = 0;
    }

    /**
     * Insere uma nova tarefa ao final da lista, redimensionando o vetor interno se necessário.
     */
    public void inserir(Tarefa tarefa) {
        if (tarefa == null) {
            throw new IllegalArgumentException("Tarefa inválida.");
        }
        garantirCapacidade();
        elementos[tamanho] = tarefa;
        tamanho++;
    }

    /**
     * Remove uma tarefa da lista pelo seu ID único.
     * Retorna true se a tarefa foi encontrada e removida, ou false caso o ID não exista.
     */
    public boolean removerPorId(int id) {
        int indice = buscarIndicePorId(id);
        if (indice == -1) {
            return false;
        }

        // Desloca os elementos posteriores uma posição para a esquerda
        for (int i = indice; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }

        elementos[tamanho - 1] = null;
        tamanho--;
        return true;
    }

    /**
     * Busca uma tarefa pelo ID e a retorna (ou null caso não seja encontrada).
     */
    public Tarefa buscarPorId(int id) {
        int indice = buscarIndicePorId(id);
        return (indice != -1) ? elementos[indice] : null;
    }

    private int buscarIndicePorId(int id) {
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Retorna a tarefa armazenada em um determinado índice da lista.
     */
    public Tarefa obter(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
        return elementos[indice];
    }

    /**
     * Substitui a tarefa em um determinado índice (utilizado nas trocas do Quick Sort).
     */
    public void atualizar(int indice, Tarefa tarefa) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
        elementos[indice] = tarefa;
    }

    public int getTamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    /**
     * Exibe todas as tarefas cadastradas no terminal.
     */
    public void listarTodas() {
        if (estaVazia()) {
            System.out.println("\n[Aviso] Nenhuma tarefa doméstica cadastrada no momento.");
            return;
        }

        System.out.println("\n=========================================================================================================");
        System.out.println("                                   LISTA DE TAREFAS DOMÉSTICAS");
        System.out.println("=========================================================================================================");
        for (int i = 0; i < tamanho; i++) {
            System.out.println(elementos[i]);
        }
        System.out.println("=========================================================================================================");
        System.out.println("Total de tarefas: " + tamanho);
    }

    private void garantirCapacidade() {
        if (tamanho == elementos.length) {
            Tarefa[] novoArray = new Tarefa[elementos.length * 2];
            for (int i = 0; i < tamanho; i++) {
                novoArray[i] = elementos[i];
            }
            elementos = novoArray;
        }
    }
}