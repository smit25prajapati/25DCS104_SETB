package kitchen.Model;

public class ItemUnavailableException extends Exception{

    public ItemUnavailableException(String item){
        super(item+ "is not in the menu");
    }
}
