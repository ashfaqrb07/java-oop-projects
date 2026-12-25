public class ZakatLivestock implements Zakat {
    private int numberOfCows;

    public ZakatLivestock(int numberOfCows) {
        this.numberOfCows = numberOfCows;
    }

    public double calculateZakat() {
        if (numberOfCows >= 30 && numberOfCows < 40) {
            return 1; // One one-year-old cow
        } else if (numberOfCows >= 40) {
            return 1; // One two-year-old cow
        } else {
            return 0; // No zakat
        }
    }
}
