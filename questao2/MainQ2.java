public class MainQ2 {
    public static void main(String[] args) {

        RiskCalculator calculator = new RiskCalculator(new AggressiveRisk());

        System.out.println("Risco (agressivo): " + calculator.calculate(5000, 20000, 25));

        calculator.setStrategy(new ModerateRisk());
        System.out.println("Risco (moderado): " + calculator.calculate(5000, 20000, 25));

        calculator.setStrategy(new ConservativeRisk());
        System.out.println("Risco (conservador): " + calculator.calculate(5000, 20000, 25));
    }
}
