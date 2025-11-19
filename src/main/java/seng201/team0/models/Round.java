package seng201.team0.models;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/**
 * Round class that represents the design of each level.
 */
public class Round {

    /** String to store round's map modifier*/
    private final String mapModifier;

    /** Int to store round number*/

    private final int roundNumber;

    /** Double to store map length*/

    private final double mapLength;

    /** ArrayList to store the carts in round and their info */
    private final ArrayList<Cart> cartsInRound;

    /**
     * A set of strings to store the type of cart resources
     */
    Set<String> cartTypes;
    /**
     * Constructor for rounds
     * @param roundNumber   The number round this is
     * @param mapLength     How long the length of the round will be
     * @param mapModifier   A modifier of the map
     * @param carts         The list of carts in the round
     */
    public Round(int roundNumber, double mapLength, String mapModifier, ArrayList<Cart> carts){
        this.roundNumber = roundNumber;
        this.mapLength = mapLength;
        this.mapModifier = mapModifier;
        this.cartsInRound = carts;
    }

    /**
     * Getter for length of map
     * @return      Double of map length
     */
    public double getMapLength(){ return mapLength; }

    /**
     * Getter for round number
     * @return      Integer of round number
     */
    public int getRoundNumber(){ return roundNumber; }

    /**
     * Method to return a set of all the types in a class so that there is only one of each
     * This is so that we can display the types that will be in the upcoming round
     * @return      The set of cart types
     */
    public Set<String> getCartTypes() {
        cartTypes = new HashSet<>();
        for (Cart cart : cartsInRound) {
            cartTypes.add(cart.getResourceType());
        }
        return cartTypes;
    }


    /**
     * Getter for the carts in a round
     * @return      The carts in the round
     */
    public ArrayList<Cart> getCartsInRound(){
        return cartsInRound;
    }

    /**
     * Getter for map modifier
     * @return      String map modifier
     */
    public String getMapModifier(){
        return mapModifier;
    }

    /**
     * Method that resets each cart in the round
     */
    public void resetRound() {
        for (Cart cart : cartsInRound) {
            cart.resetCart();
        }
    }


}
