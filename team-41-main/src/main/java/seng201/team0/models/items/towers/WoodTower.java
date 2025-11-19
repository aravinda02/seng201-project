package seng201.team0.models.items.towers;


/**
 * Class to keep track of instances WaterTower
 * Subclass of class Towers
 */
public class WoodTower extends Tower {
    /**
     * Constructor for the WoodTower class
     */
    public WoodTower() {
        super(10, 0.8f, 1, "Wood");
    }
    /**
     * Constructor with additional price parameter
     * @param price Price integer
     */

    public WoodTower(int price) {
        super(10, 0.8f, 1, "Wood", price);
    }
}





