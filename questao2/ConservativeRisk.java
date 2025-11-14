public class ConservativeRisk implements RiskStrategy {
    @Override
    public double calculateRisk(double renda, double investimentos, double idade) {
        return (investimentos / renda) * 0.7 + (70 - idade) * 0.1;
    }
}
