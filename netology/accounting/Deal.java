package netology.accounting;

public class Deal {
    private String comment;
    private int creditChange, debitChange;

    public Deal(int creditChange, int debitChange, String comment){
        this.creditChange = creditChange;
        this.debitChange = debitChange;
        this.comment = comment;
    }

    @Override
    public String toString(){
        return comment;
    }

    public int getCredit(){
        return creditChange;
    }

    public int getDebit(){
        return debitChange;
    }
}
