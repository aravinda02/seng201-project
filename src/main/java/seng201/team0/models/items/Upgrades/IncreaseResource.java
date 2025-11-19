package seng201.team0.models.items.Upgrades;


/**
 * Class to set up an Upgrade of type IncreaseResource
 */
public class IncreaseResource extends Upgrade {
    /** Value of how much tower capacity to hold resource amount will increase by */
    int increaseResourceAmount;


    /**
     * Constructor
     * @param increaseResourceAmount        how much the tower's capacity to hold resource amount will be set to
     * @param price     price of upgrade to be set to
     */
    public IncreaseResource(int increaseResourceAmount, int price){
        this.increaseResourceAmount = increaseResourceAmount;
        this.price = price;
    }


    /**
     * Getter for the increaseResourceAmount
     * @return      Return increaseResourceAmount
     */
    public int getIncreaseResourceAmount(){return this.increaseResourceAmount;}




}
