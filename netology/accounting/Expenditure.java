package netology.accounting;

public class Expenditure extends Deal{

    public Expenditure(String name, int prix){
        super(prix, 0, "Покупка <<" + name + ">> на " + prix + " руб.");
    }

}
