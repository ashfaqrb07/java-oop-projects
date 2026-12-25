public class ZakatIncome implements Zakat {
    private double annualIncome;
    private double nisab;

    public ZakatIncome(double annualIncome, double nisab) {
        this.annualIncome = annualIncome;
        this.nisab = nisab;
    }

    public double calculateZakat() {
        if (annualIncome >= nisab) {
            return annualIncome * 0.025;
        } else {
            return 0;
        }
    }
}
