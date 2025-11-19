package seng201.team0.models.items.towers;

/**
 * Class to keep track of instances FoodTower
 * Subclass of class Towers
 */
public class FoodTower extends Tower {
    /**
     * Constructor for the Food Tower class
     */
    public FoodTower(){
        super(10, 0.8f, 1, "Food");
    }
    /**
     * Constructor with additional price parameter
     * @param price Price integer
     */
    public FoodTower(int price){
        super(10, 0.8f, 1, "Food", price);
    }
}
