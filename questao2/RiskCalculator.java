public class RiskCalculator {

    private RiskStrategy strategy;

    public RiskCalculator(RiskStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(RiskStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(double renda, double investimentos, double idade) {
        return strategy.calculateRisk(renda, investimentos, idade);
    }
}
