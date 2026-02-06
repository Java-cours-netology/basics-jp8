package netology.accounting;

public class Company {
    private String title;
    private TaxSystems taxSystem;

    private int debit, credit;

    public Company(String title, TaxSystems taxSystem){
        this.title = title;
        this.taxSystem = taxSystem;
        debit = 0; credit = 0;
    }

    public void shiftMoney(int amount){
        if (amount > 0){
            debit = amount;
        } else {
            credit = Math.abs(amount);
        }
    }

    public void editTaxSystem(TaxSystems newSys){
        this.taxSystem = newSys;
    }

    public void payTaxes(){
        int totalTax = taxSystem.calcTaxFor(debit, credit);
        System.out.printf("Компания <<%s>> уплатила налог в размере: %d руб.\n", title, totalTax);
        debit = 0;
        credit = 0;
    }

    public int applyDeals(Deal[] deals){
        for (Deal deal: deals){
            debit += deal.getDebit();
            credit += deal.getCredit();
            System.out.println(deal);
        }

        int diff = debit - credit;
        payTaxes();
        return diff;
    }

    public String getTitle(){
        return title;
    }
}
