package seng201.team0.models.items.towers;

/**
 * Class to keep track of instances WaterTower
 * Subclass of class Towers
 */
public class WaterTower extends Tower {


    /** Constructor for the WaterTower class*/
    public WaterTower(){
        super(10, 0.8f, 1, "Water" );
    }
    /**
     * Constructor with additional price parameter
     * @param price Price integer
     */
    public WaterTower(int price){
        super(10, 0.8f, 1, "Water", price );
    }


}
