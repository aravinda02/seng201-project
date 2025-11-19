package seng201.team0.services;

import seng201.team0.models.Cart;

import java.util.ArrayList;

/**
 * Class to store the parameters for a round so that it can easily be created
 */
public class RoundParams {

    /** Integer to store the round number */
    int roundNumber;

    /** Float to store the mapLength */
    float mapLength;

    /** String to store the map modifier */
    String mapModifier;

    /** ArrayList to store the number of carts */
    ArrayList<Cart> carts;

    /**
     * Constructor that sets inputted values
     * @param roundNumber       Integer for what number round it is
     * @param mapLength         Float for how long the map is
     * @param mapModifier       String for the map modifier
     * @param carts             Arraylist of carts for the carts in the round
     */
    public RoundParams(int roundNumber, float mapLength, String mapModifier, ArrayList<Cart> carts) {
        this.roundNumber = roundNumber;
        this.mapLength = mapLength;
        this.mapModifier = mapModifier;
        this.carts = carts;
    }

    /**
     * Getter for the round number
     * @return  Integer round number
     */
    public int getRoundNumber() {
        return roundNumber;
    }

    /**
     * Getter for map length
     * @return      String map length
     */
    public float getMapLength() {
        return mapLength;
    }

    /**
     * Getter for map modifier
     * @return      String map modifier
     */
    public String getMapModifier() {
        return mapModifier;
    }

    /**
     * Getter for carts in the round
     * @return      Arraylist of carts
     */
    public ArrayList<Cart> getCarts() {
        return carts;
    }
}
