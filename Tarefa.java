import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Tarefa {
    private static int contadorId = 1;
    private static final DateTimeFormatter FORMATADOR_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final int id;
    private String nome;
    private final LocalDateTime dataHoraCadastro;
    private int prioridade;

    public Tarefa(String nome, int prioridade) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da tarefa não pode ser vazio.");
        }
        if (prioridade < 1 || prioridade > 5) {
            throw new IllegalArgumentException("A prioridade deve estar entre 1 e 5.");
        }

        this.id = contadorId++;
        this.nome = nome.trim();
        this.prioridade = prioridade;
        this.dataHoraCadastro = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome.trim();
        }
    }

    public LocalDateTime getDataHoraCadastro() {
        return dataHoraCadastro;
    }

    public String getDataHoraFormatada() {
        return dataHoraCadastro.format(FORMATADOR_DATA_HORA);
    }

    public int getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(int prioridade) {
        if (prioridade >= 1 && prioridade <= 5) {
            this.prioridade = prioridade;
        }
    }

    public String getDescricaoPrioridade() {
        switch (prioridade) {
            case 1:
                return "1 - Muito baixa";
            case 2:
                return "2 - Baixa";
            case 3:
                return "3 - Média";
            case 4:
                return "4 - Alta";
            case 5:
                return "5 - Muito alta";
            default:
                return "Desconhecida";
        }
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %-3d | Tarefa: %-28s | Prioridade: %-16s | Cadastro: %s",
                id, nome, getDescricaoPrioridade(), getDataHoraFormatada()
        );
    }
}