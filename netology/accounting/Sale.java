package netology.accounting;

public class Sale extends Deal{

    public Sale(String name, int prix){
        super(0, prix, "Продажа <<" + name + ">> на " + prix + " руб.");
    }

}
