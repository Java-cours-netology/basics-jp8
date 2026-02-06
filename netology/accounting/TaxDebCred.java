package netology.accounting;

public class TaxDebCred extends TaxSystems{

    public TaxDebCred(){
        super("УСН доходы минус расходы");
    }

    @Override
    public int calcTaxFor(int debit, int credit){
        int difference = debit - credit;
        if (difference > 0){
            return (int) (difference * 0.15);
        } else {
            return 0;
        }
    }
}
