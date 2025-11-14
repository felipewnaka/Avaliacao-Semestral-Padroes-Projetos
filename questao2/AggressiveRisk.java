public class AggressiveRisk implements RiskStrategy {
    @Override
    public double calculateRisk(double renda, double investimentos, double idade) {
        return (investimentos / renda) * 2 + (30 - idade) * 0.5;
    }
}
