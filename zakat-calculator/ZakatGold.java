public class ZakatGold implements Zakat {
    private double goldInGrams;
    private double goldPricePerGram;
    private final double nisabInGrams = 85.0;

    public ZakatGold(double goldInGrams, double goldPricePerGram) {
        this.goldInGrams = goldInGrams;
        this.goldPricePerGram = goldPricePerGram;
    }

    public double calculateZakat() {
        if (goldInGrams >= nisabInGrams) {
            double totalValue = goldInGrams * goldPricePerGram;
            return totalValue * 0.025;
        } else {
            return 0;
        }
    }
}
