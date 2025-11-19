package seng201.team0.models;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import seng201.team0.services.GameManager;
import seng201.team0.services.PlayerInfoService;
import seng201.team0.services.RoundService;

/**
 * Representation of a cart in the game that carries a type of resource, which it can carry up to a certain amount of.
 * It has speed, gives a reward on filling it and loses the player the game if it reaches the end without being filled
 */
public class Cart{
    /** How many of a resource the cart can carry */
    int size;
    /** What kind of resource the cart carries */
    String resourceType;
    /** The speed of the car */
    float speed;
    /** The current fill of the cart */
    int currentFill;
    /** Double property for carts track progress so UI can be notified */
    private final DoubleProperty trackProgress = new SimpleDoubleProperty();
    /** Double property for carts fill level so UI can be notified */
    private final DoubleProperty fillLevel = new SimpleDoubleProperty();
    /** Boolean property for whether cart is full to notify UI and game logic */
    private final BooleanProperty isFull = new SimpleBooleanProperty(false);
    /** Boolean property for whether cart has reached the end to notify UI and game logic */
    private final BooleanProperty hasReachedTheEnd = new SimpleBooleanProperty(false);
    /** Double value of how far the cart has travelled */
    private double trackDistanceTravelled;
    /** Round service instance */
    private RoundService roundService;
    /** Game Manager instance */
    private final GameManager gameManager;
    /** PlayerInfoService instance */
    private final PlayerInfoService playerInfoService = new PlayerInfoService();
    /** Amount of money the cart rewards the player when it's filled */
    private final int rewardMoney;


    /**
     * Constructor
     * Sets up listeners that watch for the cart to be filled and for the cart to reach the end
     * @param gameManager   instance of the game manager
     * @param size          maximum amount of resource the cart can hold
     * @param resourceType  type of resource cart holds
     * @param speed         speed cart moves
     * @param rewardMoney   money that the cart rewards the player with when filled
     */
    public Cart(GameManager gameManager, int size, String resourceType, float speed, int rewardMoney){
        this.rewardMoney = rewardMoney;
        this.size = size;
        this.resourceType = resourceType;
        this.speed = speed;
        this.gameManager = gameManager;
        updateFillPercentage();
        setupListeners();
        addCartListeners(this);

    }

    /**
     * Sets up listeners to listen to changes related to the cart
     */
    private void setupListeners() {
        setupFillLevelListener();
        setupFullnessListener();
        setupTrackProgressListener();
    }

    /**
     * Sets up listener to listen to changes to cart's fill level. If it is full, isFull will be set to true,
     * if not it will be false.
     */
    private void setupFillLevelListener() {
        fillLevel.addListener((obs, oldVal, newVal) ->
                isFull.set(newVal.doubleValue() == 1.0)
        );
    }

    /**
     * Sets up listener to listen to changes in cart's fullness. If cart is full, it will be removed
     * from the current round.
     */
    private void setupFullnessListener() {
        isFull.addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                roundService = RoundService.getInstance();
                playerInfoService.setMoney(playerInfoService.getMoney() + this.rewardMoney);
                roundService.removeCartFromRound(this, gameManager.getCurrentRound());
            }
        });
    }

    /**
     * Sets up listener to listen to changes in cart's track progress. If it has reached the end,
     * hasReachedTheEnd will be set to true.
     */
    private void setupTrackProgressListener() {
        trackProgress.addListener((obs, oldVal, newVal) ->
                hasReachedTheEnd.set(newVal.doubleValue() == 1.0)
        );
    }

    /**
     * Adds listeners to a cart for when it's reached the end and when it's fill
     * When the cart reaches the end, ends the game
     * When the cart is filled, remove it from the list and give the player money
     * @param cart Cart to add the listeners to
     */
    public void addCartListeners(Cart cart) {
        cart.hasReachedTheEndProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                gameManager.closeGameplayLoss();
            }
        });
        cart.fillLevelProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal.doubleValue() == 1.0) {
                playerInfoService.setMoney(playerInfoService.getMoney() + cart.getRewardMoney());
                gameManager.getObservableCarts().remove(cart);


            }
        });
    }

    /**
     * Method that sets the fill level of the cart and updates its fill percent
     * @param currentFill   amount to set the fill level to
     */
    public void setCurrentFill(int currentFill){

        this.currentFill = currentFill;
        updateFillPercentage();

    }

    /**
     * Gets the current fill level of the cart
     * @return The current fill level
     */
    public int getCurrentFill(){
        return currentFill;
    }

    /**
     * Updates fill level property based on fill level and size
     */
    public void updateFillPercentage(){
        if (size != 0){
            double newValue = (double) currentFill / size;
            fillLevel.set(newValue);
        } else {
            fillLevel.set(0);
        }
    }

    /**
     * Updates the distance the cart travelled based on speed over time
     * @param deltaTime     Time elapsed since last update
     * @param roundService  Service that handles round information
     */
    public void updateTrackDistanceTravelled(double deltaTime, RoundService roundService) {
        trackDistanceTravelled += speed * deltaTime;
        updateTrackProgress(roundService);
    }

    /**
     * Updates the track progress based on distance travelled over total distance to travel
     * @param roundService  Service that handles round information
     */
    public void updateTrackProgress(RoundService roundService){
        if (trackDistanceTravelled / roundService.getTrackDistanceForRound() >= 1){
            trackProgress.set(1);
            return;
        }
        if (roundService.getTrackDistanceForRound() > 0) {
            double newTrackProgress = trackDistanceTravelled / roundService.getTrackDistanceForRound();
            trackProgress.set(newTrackProgress);
        }
    }

    /**
     * Gets the track progress property
     * @return The track progress property
     */
    public DoubleProperty trackProgressProperty() {
        return trackProgress;
    }

    /**
     * Gets the fill level property.
     *
     * @return The fill level property
     */
    public DoubleProperty fillLevelProperty() {
        return fillLevel;
    }
    /**
     * Gets the property that registers when the cart has reached the end of the track.
     *
     * @return The property indicating if the cart has reached the end of the track
     */
    public BooleanProperty hasReachedTheEndProperty() {
        return hasReachedTheEnd;
    }

    /**
     * Sets the size of the cart
     * @param size      New size of the cart
     */
    public void setSize(int size){
        this.size = size;
    }


    /**
     * Sets the speed of the cart
     * @param speed     The new speed of the cart
     */
    public void setSpeed(float speed){
        this.speed = speed;
    }

    /**
     * Gets the size of the cart
     * @return      Returns cart's size
     */
    public int getSize(){return this.size;}

    /**
     * Gets the resource type of the cart
     * @return      Returns cart's resource type
     */
    public String getResourceType(){return this.resourceType;}

    /**
     * Gets the speed of the cart
     * @return      Returns cart's resource type
     */
    public float getSpeed(){return this.speed;}


    /**
     * Gets the track distance the cart has travelled
     * @return      Returns cart's travelled distance
     */
    public double getTrackDistance(){return this.trackDistanceTravelled;}

    /**
     * Gets the money the cart rewards the player with
     *
     * @return The reward money
     */
    public int getRewardMoney() {
        return rewardMoney;
    }
    /**
     * Resets the cart to its original state.
     */
    public void resetCart() {
        currentFill = 10;
        trackDistanceTravelled = 0;
        trackProgress.set(0);
        fillLevel.set((double) currentFill / size);
        isFull.set(false);
        hasReachedTheEnd.set(false);
    }
}
