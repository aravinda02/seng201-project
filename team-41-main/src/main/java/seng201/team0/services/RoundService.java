package seng201.team0.services;
import seng201.team0.models.Cart;
import seng201.team0.models.Round;

import java.util.*;


public class RoundService {

    /**
     * Instance of RoundService to be used in RoundService
     */
    private static RoundService instance;

    /**
     * Variable of type GameManager to be used in RoundService
     */
    private final GameManager gameManager;

    /**
     * Constructor to get instance of necessary singletons
     */
    public RoundService(GameManager gameManager){
        this.gameManager = gameManager;
    }

    /**
     * Creates test instance of round service for testing purposes
     * @param gameManager       GameManager to initialize roundService
     * @return      Returns a test instance of RoundService
     */
    public static RoundService createTestInstance(GameManager gameManager){
        return new RoundService(gameManager);
    }

    /**
     * Sets instance of Round Service
     * @param roundService      roundService to set instance to
     */
    public static void setInstance(RoundService roundService){
        instance = roundService;
    }

    /**
     * Method to get the reference to the service class' single instance
     * @return single instance of the class
     */
    public static synchronized RoundService getInstance(GameManager gameManager) {
        if (instance == null) {
            instance = new RoundService(gameManager);
        }
        return instance;
    }

    /**
     * Gets instance of Round Service
     * @return      returns instance of Round Service
     */
    public static synchronized RoundService getInstance() {
        if (instance == null) {
            throw new IllegalStateException("RoundService is not initialized");
        }
        return instance;
    }

    /**
     * Method to get the carts in a specific round
     * @param currentRound  Integer value of the current round to be used to find the round in the rounds map
     * @return              Returns a new ArrayList of the round
     */
    public List<Cart> getCartsForRound(int currentRound) {
        Map<Integer, Round> rounds = gameManager.getRounds();
        if (rounds.containsKey(currentRound)) {
            Round round = rounds.get(currentRound);
            if (round != null) {
                return new ArrayList<>(round.getCartsInRound());
            }
        }
        return new ArrayList<>();
    }

    /**
     * Method to get the length of the track in a specific round
     * @return  double value of the length of the track in a round
     */
    public double getTrackDistanceForRound(){
        Map<Integer, Round> rounds = gameManager.getRounds();
        int currentRound = gameManager.getCurrentRound();
        return rounds.get(currentRound).getMapLength();
    }

    /**
     * Method to remove a specific cart from a specific round
     * @param cart          cart passed in to remove from the round
     * @param currentRound  Integer round to find the round
     */
    public void removeCartFromRound(Cart cart, int currentRound) {
        Map<Integer, Round> rounds = gameManager.getRounds();
        if (rounds.containsKey(currentRound)) {
            Round round = rounds.get(currentRound);
            List<Cart> carts = round.getCartsInRound();

            carts.remove(cart);

        }


    }



    /**
     * Method to return a set of all the types in a class so that there is only one of each
     * This is so that we can display the types that will be in the upcoming round
     * @param round     The round to get the cart types from
     * @return          The set of cart types
     */
    public Set<String> getCartTypes(Round round) {
        Set<String> cartTypes = new HashSet<>();
        for (Cart cart : round.getCartsInRound()) {
            cartTypes.add(cart.getResourceType());
        }
        return cartTypes;
    }

    /**
     * Method to create the string representation to be displayed to the user of what types of carts will
     * be in the round
     * @param round     The round to get the cart types string from
     * @return          The created string
     */
    public String makeCartTypeString(Round round) {
        StringBuilder cartTypeBuilder = new StringBuilder();
        Set<String> cartTypes = getCartTypes(round);
        if (round.getCartsInRound().size() == 1) {
            cartTypeBuilder.append(" 1 cart of type: ");
        } else {
            cartTypeBuilder.append(round.getCartsInRound().size()).append(" carts of types: ");
        }
        for (String cartType : cartTypes) {
            cartTypeBuilder.append(cartType).append(" ");
        }
        if (cartTypeBuilder.length() > 11) {
            cartTypeBuilder.setLength(cartTypeBuilder.length() - 1);
        }
        return cartTypeBuilder.toString();
    }

    /**
     * Method to create the string representation to be displayed to the user of the length of the map
     * and if any modifiers, what they are
     * @param round     The round to get the map info string from
     * @return          The created string
     */
    public String makeMapInfoString(Round round) {
        StringBuilder mapStringBuilder = new StringBuilder();

        if (!round.getMapModifier().isEmpty()) {
            mapStringBuilder.append("Map Length: ").append(round.getMapLength()).append("m, ");
            mapStringBuilder.append("Map Modifier: ").append(round.getMapModifier());
        } else {
            mapStringBuilder.append("Map Length: ").append(round.getMapLength()).append("m");
        }
        return mapStringBuilder.toString();
    }

    /**
     * Resets the round
     * @param round     round that will be reset
     */
    public void resetRound(Round round){
        round.resetRound();
    }


    /**
     * Method to create a new round
     * @param roundNumber       the Integer number of the round
     * @param mapLength         the float length of the track in the round
     * @param mapModifier       the String modifier of the round
     * @param carts             the ArrayList of carts in the round
     * @return                  Returns the created round
     */
    public Round createRound(int roundNumber, float mapLength, String mapModifier, ArrayList<Cart> carts) {
        return new Round(roundNumber, mapLength, mapModifier, carts);
    }


}
