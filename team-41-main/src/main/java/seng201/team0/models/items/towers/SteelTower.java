package seng201.team0.models.items.towers;

/**
 * Class to keep track of instances SteelTower
 * Subclass of class Towers
 */
public class SteelTower extends Tower {
    /**
     * Constructor for the Food Tower class
     */
    public SteelTower() {
        super(10, 0.8f, 1, "Steel");
    }
    /**
     * Constructor with additional price parameter
     * @param price Price integer
     */
    public SteelTower(int price) {
        super(10, 0.8f, 1, "Steel", price);
    }
}


