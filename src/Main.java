import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Main {
    public static void main(String[] args) {

        // Evento com data atual
        Evento evento = new Evento(
                "Reunião",
                LocalDateTime.now(),
                DiaDaSemana.SEGUNDA
        );

        System.out.println("=== Evento Original ===");
        evento.exibirEvento();

        // Adicionando 5 dias
        LocalDateTime novaData = evento.getDataHora().plusDays(5);
        evento.setDataHora(novaData);

        System.out.println("\n=== Após adicionar 5 dias ===");
        evento.exibirEvento();

        // Fusos horários
        ZoneId zonaSP = ZoneId.of("America/Sao_Paulo");
        ZoneId zonaGMT = ZoneId.of("GMT");

        // Convertendo (LocalDateTime -> ZonedDateTime)
        ZonedDateTime dataSP = evento.getDataHora().atZone(zonaSP);
        ZonedDateTime dataGMT = dataSP.withZoneSameInstant(zonaGMT);

        System.out.println("\n=== Conversões de Fuso ===");
        System.out.println("São Paulo (BRT): " + dataSP);
        System.out.println("GMT: " + dataGMT);
    }
}