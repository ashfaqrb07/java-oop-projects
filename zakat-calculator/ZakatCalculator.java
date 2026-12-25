import java.util.Scanner;

public class ZakatCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of dependents: ");
        int dependents = scanner.nextInt();
        System.out.print("Enter amount per person (e.g. 10.0): ");
        double fitrahAmount = scanner.nextDouble();
        Zakat zakatFitrah = new ZakatFitrah(dependents, fitrahAmount);

        System.out.print("Enter total grams of gold: ");
        double goldGrams = scanner.nextDouble();
        System.out.print("Enter current gold price per gram (RM): ");
        double goldPrice = scanner.nextDouble();
        double nisab = 85 * goldPrice;  // Automatically calculated nisab
        Zakat zakatGold = new ZakatGold(goldGrams, goldPrice);

        System.out.print("Enter annual income (RM): ");
        double income = scanner.nextDouble();
        Zakat zakatIncome = new ZakatIncome(income, nisab);

        System.out.print("Enter total savings amount (RM): ");
        double savings = scanner.nextDouble();
        Zakat zakatSavings = new ZakatSavings(savings, nisab);

        System.out.print("Enter number of cows owned: ");
        int cows = scanner.nextInt();
        Zakat zakatLivestock = new ZakatLivestock(cows);

        System.out.print("Enter current business assets value (RM): ");
        double assets = scanner.nextDouble();
        System.out.print("Enter liabilities amount (RM): ");
        double liabilities = scanner.nextDouble();
        Zakat zakatBusiness = new ZakatBusiness(assets, liabilities);

        System.out.print("Enter total agricultural produce in kg: ");
        double produce = scanner.nextDouble();
        System.out.print("Is irrigation natural? (true/false): ");
        boolean naturalIrrigation = scanner.nextBoolean();
        Zakat zakatAgriculture = new ZakatAgriculture(produce, naturalIrrigation);

        System.out.println("\n--- ZAKAT RESULTS ---");
        System.out.println("Zakat Fitrah: RM" + zakatFitrah.calculateZakat());
        System.out.println("Zakat on Income: RM" + zakatIncome.calculateZakat());
        System.out.println("Zakat on Gold: RM" + zakatGold.calculateZakat());
        System.out.println("Zakat on Savings: RM" + zakatSavings.calculateZakat());
        System.out.println("Zakat on Livestock: " + zakatLivestock.calculateZakat() + " cow(s)");
        System.out.println("Zakat on Business: RM" + zakatBusiness.calculateZakat());
        System.out.println("Zakat on Agriculture: " + zakatAgriculture.calculateZakat() + " kg");

        scanner.close();
    }
}
