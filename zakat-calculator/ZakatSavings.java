public class ZakatSavings implements Zakat {
    private double savingsAmount;
    private double nisab;

    public ZakatSavings(double savingsAmount, double nisab) {
        this.savingsAmount = savingsAmount;
        this.nisab = nisab;
    }

    public double calculateZakat() {
        if (savingsAmount >= nisab) {
            return savingsAmount * 0.025;
        } else {
            return 0;
        }
    }
}
