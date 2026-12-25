public class ZakatBusiness implements Zakat {
    private double currentAssets;
    private double liabilities;

    public ZakatBusiness(double currentAssets, double liabilities) {
        this.currentAssets = currentAssets;
        this.liabilities = liabilities;
    }

    public double calculateZakat() {
        double netAssets = currentAssets - liabilities;
        if (netAssets > 0) {
            return netAssets * 0.025;
        } else {
            return 0;
        }
    }
}
