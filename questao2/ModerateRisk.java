public class ModerateRisk implements RiskStrategy {
    @Override
    public double calculateRisk(double renda, double investimentos, double idade) {
        return (investimentos / renda) * 1.2 + (50 - idade) * 0.2;
    }
}
