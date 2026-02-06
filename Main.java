import netology.accounting.*;

public class Main {
    public static void main(String[] args) {
        int profit;
        TaxSystems turTaxSystem = new TaxDebCred();
        Company myCompany = new Company("Lovemark", turTaxSystem);

        Deal[] deals = {
                new Sale("Coffee milk drinks", 75_000), new Expenditure("Big Cups", 7_500),
                new Sale("Snakes", 107_000), new Expenditure("Little Cups", 6_300),
                new Sale("Pastries", 56_000), new Expenditure("Packages", 17_500),
                new Sale("Cold Brew & Batches", 34_000), new Expenditure("Coffee Bean", 109_000)
        };

        System.out.printf("First tax system for my company %s:\n", myCompany.getTitle());
        profit = myCompany.applyDeals(deals);
        System.out.printf("Profit after deals: %d rub.\n\n", profit);

        System.out.printf("Second tax system for my company %s:\n", myCompany.getTitle());
        turTaxSystem = new TaxDeb();
        myCompany.editTaxSystem(turTaxSystem);
        profit = myCompany.applyDeals(deals);
        System.out.printf("Profit after deals: %d rub.\n", profit);
    }
}
