public class WeeklyReport implements Report {
    @Override
    public void prepare() {
        System.out.println("Preparando Relatório Semanal: agregando dados da semana e priorizando métricas de desempenho.");
    }

    @Override
    public void generate() {
        System.out.println("Gerando Relatório Semanal em formato Excel.");
    }
}
