package kitchen.Model;

public class OnlineCounter extends Counter{

    public OnlineCounter(String[] items, DaySales sales){
        super("online", items, sales);

    }
    public int extraCharge(){
        return 40;
    }
}
