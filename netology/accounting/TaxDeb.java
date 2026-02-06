package netology.accounting;

public class TaxDeb extends TaxSystems{
    public TaxDeb(){
        super("УСН 6% от доходов");
    }

    @Override
    public int calcTaxFor(int debit, int credit){
        return (int) (debit * 0.06);
    }
}