public class ZakatFitrah implements Zakat {
    private int numberOfDependents;
    private double amountPerPerson;

    public ZakatFitrah(int numberOfDependents, double amountPerPerson) {
        this.numberOfDependents = numberOfDependents;
        this.amountPerPerson = amountPerPerson;
    }

    public double calculateZakat() {
        return numberOfDependents * amountPerPerson;
    }
}
