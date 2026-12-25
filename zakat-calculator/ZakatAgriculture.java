public class ZakatAgriculture implements Zakat {
    private double produceWeightKg;
    private boolean isIrrigatedNaturally;
    private final double nisabKg = 653.0;

    public ZakatAgriculture(double produceWeightKg, boolean isIrrigatedNaturally) {
        this.produceWeightKg = produceWeightKg;
        this.isIrrigatedNaturally = isIrrigatedNaturally;
    }

    public double calculateZakat() {
        if (produceWeightKg >= nisabKg) {
            double rate = isIrrigatedNaturally ? 0.10 : 0.05;
            return produceWeightKg * rate;
        } else {
            return 0;
        }
    }
}
