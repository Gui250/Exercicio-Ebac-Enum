import java.time.LocalDateTime;
public class Evento {
    private String nome;
    private LocalDateTime dataHora;
    private DiaDaSemana diaDaSemana;


    Evento(String nome, LocalDateTime dataHora, DiaDaSemana diaDaSemana) {
        this.nome = nome;
        this.dataHora = dataHora;
        this.diaDaSemana = diaDaSemana;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public void exibirEvento() {
        System.out.println("********Evento********");
        System.out.println("Nome do evento: " + nome);
        System.out.println("Data e Hora: " +  dataHora);
        System.out.println("Dia da semana: " + diaDaSemana);
    }
}
