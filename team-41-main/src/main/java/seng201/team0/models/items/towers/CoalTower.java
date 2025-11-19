package seng201.team0.models.items.towers;

/**
 * Class to keep track of instances CoalTower
 * Subclass of class Towers
 */
public class CoalTower extends Tower {


    /**
     * Constructor for the Coal Tower
     */
    public CoalTower() {
        super(30, 2f, 1, "Coal");
    }

    /**
     * Constructor with additional price parameter
     * @param price Price integer
     */
    public CoalTower(int price) {
        super(30, 2, 1, "Coal", price);
    }


}
