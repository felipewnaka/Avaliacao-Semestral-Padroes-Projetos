public class DailyReport implements Report {
    @Override
    public void prepare() {
        System.out.println("Preparando Relatório Diário: coletando dados do dia e métricas de produtividade.");
    }

    @Override
    public void generate() {
        System.out.println("Gerando Relatório Diário em formato PDF.");
    }
}
