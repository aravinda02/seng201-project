package seng201.team0.services;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.util.Duration;
import seng201.team0.models.Cart;
import seng201.team0.models.Round;
import seng201.team0.models.items.Upgrades.FixTower;
import seng201.team0.models.items.Upgrades.Upgrade;
import seng201.team0.models.items.towers.Tower;

import java.util.*;
import java.util.function.Consumer;

/**
 * Class to manage state of game
 */
public class GameManager {

    /** Int to store the information of the currentRound that is being played */
    private int currentRound;
    /** Int to store the information of the remaining rounds to be played */
    private int remainingRounds;

    /** Service class playerInfoService to store and access player data */
    private PlayerInfoService playerInfoService;

    /** Service class roundService to store and access round data */

    private final RoundService roundService;

    /** Map to store and access round information for each easy round */
    private Map<Integer, Round> easyRounds;

    /** Map to store and access round information for each hard round */

    private Map<Integer, Round> hardRounds;

    /** ObservableList representing an ObservableList of Cart objects. Allows for dynamic tracking of changes to its contents. */
    private final ObservableList<Cart> observableCarts = FXCollections.observableArrayList();

    /** Field to store timeline of game */
    private Timeline timeline;


    /** Consumer to store data for the launcher for main screen */
    private final Consumer<GameManager> mainLauncher;

    /** Consumer to store data for the launcher for gameplay screen */

    private final Consumer<GameManager> gameplayLauncher;

    /** Consumer to store data for the launcher for beforeRound screen */

    private final Consumer<GameManager> beforeRoundLauncher;

    /** Consumer to store data for the launcher for towerSelection screen */

    private final Consumer<GameManager> towerSelectionLauncher;

    /** Consumer to store data for the launcher for towerNameSelection screen */

    private final Consumer<GameManager> towerNameSelectionLauncher;

    /** Consumer to store data for the launcher for end screen */
    private final Consumer<GameManager> endScreenLauncher;
    private final Runnable clearScreen;
    /**
     * Boolean to make listeners that react to changes not occur when resetting the game
     */
    private boolean clearanceMode = false;

    /** Boolean to store whether the player has won the game or not */
    private boolean hasWon = false;

    /**
     * Constructor
     * Sets up listener on carts that detect when the game is won
     * @param mainLauncher                  Launcher for main screen
     * @param gameplayLauncher              Launcher for gameplay screen
     * @param beforeRoundLauncher           Launcher for before round screen
     * @param towerSelectionLauncher        Launcher for tower selection screen
     * @param towerNameSelectionLauncher    Launcher for tower name selection screen
     * @param endScreenLauncher             Launcher for end screen
     * @param clearScreen                   Runnable to clear screen
     */
    public GameManager(Consumer<GameManager> mainLauncher,
                       Consumer<GameManager> gameplayLauncher,
                       Consumer<GameManager> beforeRoundLauncher,
                       Consumer<GameManager> towerSelectionLauncher,
                       Consumer<GameManager> towerNameSelectionLauncher,
                       Consumer<GameManager> endScreenLauncher,
                       Runnable clearScreen
    )
    {
        this.mainLauncher = mainLauncher;
        this.gameplayLauncher = gameplayLauncher;
        this.beforeRoundLauncher = beforeRoundLauncher;
        this.towerSelectionLauncher = towerSelectionLauncher;
        this.towerNameSelectionLauncher = towerNameSelectionLauncher;
        this.endScreenLauncher = endScreenLauncher;
        this.clearScreen = clearScreen;
        launchMainScreen();
        roundService = RoundService.getInstance(this);
        this.playerInfoService = PlayerInfoService.getInstance();

        observableCarts.addListener((ListChangeListener<Cart>) change -> {
            if (observableCarts.isEmpty() && !(clearanceMode)) {
                closeGameplayWin();
            }
        });


    }



    /**
     * Method to launch main screen
     */
    public void launchMainScreen() {
        mainLauncher.accept(this);
    }

    /**
     * Method to launch tower selection screen
     */
    public void launchTowerSelection() {
        towerSelectionLauncher.accept(this);
    }

    /**
     * Method to launch tower name selection screen
     */
    public void launchTowerNameSelection() {
        towerNameSelectionLauncher.accept(this);
    }

    /**
     * Method to launch before round screen
     */
    public void launchBeforeRound() {
        beforeRoundLauncher.accept(this);
    }

    /**
     * Method to launch gameplay screen
     */
    public void launchGameplay() {
        gameplayLauncher.accept(this);
    }

    /**
     * Method to launch end screen
     */
    public void launchEndScreen() { endScreenLauncher.accept(this);}

    /**
     * Method that clears main screen and opens tower selection
     */
    public void closeMainScreen() {

        clearScreen.run();
        launchTowerSelection();
    }

    /**
     * Method that clears tower selection and opens tower name selection
     */
    public void closeTowerSelection() {
        clearScreen.run();
        launchTowerNameSelection();
    }
    /**
     * Method that clears tower name selection, starts the new round in code and opens before round screen
     */
    public void closeTowerNameSelection() {
        clearScreen.run();
        startNewRound();
        launchBeforeRound();


    }
    /**
     * Method that clears before round, starts the timeline loop and opens the gameplay
     */
    public void closeBeforeRound() {
        clearScreen.run();
        launchGameplay();
        startUpdateLoop();

    }
    /**
     * Method to be called on game lost
     * Sets the game to not having been won, clears the gameplay screen, opens the end screen and stops the timeline loop
     */
    public void closeGameplayLoss() {
        hasWon = false;
        closeGameplay();
        timeline.stop();
    }
    /**
     * Method to be called on game won
     * Sets the game to having been won and checks if it's the last round
     * If so, clear the gameplay screen, and open end screen
     * If not, clear the gameplay screen, start new round and open the before round screen
     * Stop the timeline
     */
    public void closeGameplayWin(){
        hasWon = true;
        if (remainingRounds == 0){
            closeGameplay();
        }
        else {
            clearScreen.run();
            startNewRound();
            launchBeforeRound();
        }
        timeline.stop();

    }
    /**
     * Method that resets game state
     */
    public void closeScreenPlayAgain() {
        resetGameState();
    }

    /**
     * Method that closes gameplay and launches the end screen
     */
    public void closeGameplay(){
        clearScreen.run();
        launchEndScreen();
    }
    /**
     * Method that closes the app
     */
    public void closeGame(){
        clearScreen.run();
        System.exit(0);
    }

    public void closeBeforeRoundLoss(){
        hasWon = false;
        clearScreen.run();
        launchEndScreen();
    }
    /**
     * Getter for hasWon boolean
     */
    public boolean getHasWon(){
        return hasWon;
    }




    /**
     * Method that updates state.
     * If it's not the first round being played, then method will check if a
     * tower is broken, if an upgrade gets randomly added, and will also increase the xp
     * of each tower after finishing a round.
     */
    public void startNewRound() {
        setCurrentRound(currentRound += 1);
        setRemainingRounds();
        if (easyRounds == null && hardRounds == null) {
            setUpRounds();
        } else {
            if (playerInfoService.getDifficulty().equals("Easy")){
                playerInfoService.setMoney(playerInfoService.getMoney() + 100);
            }else {
                playerInfoService.setMoney(playerInfoService.getMoney() + 200);
            }
            for (Tower tower : playerInfoService.getTowers()) {
                tower.increaseXP(50);
                if (!tower.getIsTowerBroken()) {
                    tower.setChanceOfBreaking(tower.getChanceOfBreaking() + 0.1);
                }
                RandomEventService randomEventService = new RandomEventService(tower);
                if (randomEventService.doesTowerBreak()) {
                    tower.setIsTowerBroken(true);
                }
                if (randomEventService.doesIncreaseOccur()) {
                    Upgrade randomUpgrade = randomEventService.getRandomUpgrade();
                    tower.applyUpgrade(randomUpgrade);
                }
            }
        }

        boolean hasWorkingTowers = false;
        for (Tower tower: playerInfoService.getTowers()) {
            if (!tower.getIsTowerBroken()){
                hasWorkingTowers = true;
                break;
            }
        }
        boolean hasFixUpgrade = false;
        for (Upgrade upgrade: playerInfoService.getUpgrades()) {
            if (upgrade instanceof FixTower){
                hasFixUpgrade = true;
                break;
            }
        }

        if (!hasWorkingTowers && !hasFixUpgrade && playerInfoService.getMoney() < 40) {
            closeBeforeRoundLoss();
        }


    }



    /**
     * Method that makes each tower try and unload into a cart and updates the distance the carts have travelled
     * @param deltaTime The interval of the ticks
     */
    public void update(double deltaTime) {
        List<Cart> cartsCopy = new ArrayList<>(observableCarts);

        for (Tower tower : playerInfoService.getMainPlayerTowers()) {
            boolean actionTaken = false;
            for (Cart cart : cartsCopy) {
                if (tower.getResourceType().equals(cart.getResourceType()) && !actionTaken) {
                    tower.unload(deltaTime, cart);
                    actionTaken = true;
                }
            }
        }
        for (Cart cart : observableCarts) {
            cart.updateTrackDistanceTravelled(deltaTime, roundService);
        }

    }

    /**
     * Method to start the games update loop
     */
    public void startUpdateLoop() {
        timeline = new Timeline(new KeyFrame(Duration.millis(100), e -> update(0.1)));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    /**
     * @return observable list of carts
     */
    public ObservableList<Cart> getObservableCarts() {
        return observableCarts;
    }

    /**
     * Method that adds a cart to the observable list of carts for the round and
     * adds the listeners to the cart
     * @param cart      Given cart to have logic applied to
     */
    public void addCart(Cart cart) {
        Platform.runLater(() -> {
            observableCarts.add(cart);
        });
    }

    /**
     * Method that initializes the carts
     * Adds carts to the observable list every two seconds, so they don't go all at once
     * @param carts List of carts that are fed into the observable list
     */
    public void initializeCarts(List<Cart> carts) {
        if (!carts.isEmpty()) {
            addCart(carts.remove(0));
            Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), event -> {
                if (!carts.isEmpty()) {
                    addCart(carts.remove(0));
                }
            }));
            timeline.setCycleCount(carts.size());
            timeline.play();
        }
    }


    /**
     * Getter for current round
     * @return current round
     */
    public int getCurrentRound() {
        return currentRound;
    }

    /**
     * setter for current round
     *
     * @param currentRound input to set the current round
     */
    public void setCurrentRound(int currentRound) {
        this.currentRound = currentRound;
    }

    /**
     * Getter for the remaining rounds
     *
     * @return returns remaining rounds
     */
    public int getRemainingRounds() {
        return remainingRounds;
    }

    /**
     * Method to calculate how many rounds are left
     * @return number of rounds that are left
     */
    public int calculateRemainingRounds() {
        return playerInfoService.getRounds() - currentRound;
    }

    /**
     * Sets an instance of playerInfoService to be used in GameManager
     * @param playerInfoService     Instance of playerInfoService to be used
     */
    public void setPlayerInfoService(PlayerInfoService playerInfoService){
        this.playerInfoService = playerInfoService;
    }


    /**
     * Method that sets how many rounds are remaining by calling calculateRemainingRounds
     */
    public void setRemainingRounds() {
        remainingRounds = calculateRemainingRounds();
    }

    /**
     * Method to get the rounds of the game from the Game Manager class
     * @return The rounds
     */
    public Map<Integer, Round> getRounds() {
        if (Objects.equals(playerInfoService.getDifficulty(), "Easy")){
            return easyRounds;
        }
        else {
            return hardRounds;
        }
    }


    /**
     * Method to set up all the rounds. There will be a difference in rounds based off whether the player picks the "Easy"
     * or "Hard" difficulties.
     */
    private void setUpRounds() {
        easyRounds = new HashMap<>();
        hardRounds = new HashMap<>();
        RoundParams[] easyRoundParamsArray = {
                new RoundParams(1, 10f, "", new ArrayList<>(List.of(
                        new Cart(this, 100, "Wood", 0.5f, 50)
                ))),
                new RoundParams(2, 12f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Food", 1f, 50),
                        new Cart(this, 100, "Wood", 1f, 50)

                ))),
                new RoundParams(3, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Wood", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50)
                ))),
                new RoundParams(4, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 50),
                        new Cart(this, 100, "Coal", 1f, 50)
                ))),
                new RoundParams(5, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Steel", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50)
                ))),
                new RoundParams(6, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Steel", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50),
                        new Cart(this, 100, "Wood", 1f, 50)
                ))),
                new RoundParams(7, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50),
                        new Cart(this, 100, "Food", 1f, 50)
                ))),
                new RoundParams(8, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Coal", 1f, 50),
                        new Cart(this, 100, "Water", 1f, 50),
                        new Cart(this, 100, "Coal", 1f, 50)
                ))),
                new RoundParams(9, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Coal", 1f, 50),
                        new Cart(this, 100, "Coal", 1f, 50),
                        new Cart(this, 100, "Coal", 1f, 50)
                ))),
                new RoundParams(10, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 50),
                        new Cart(this, 100, "Wood", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50)
                ))),
                new RoundParams(11, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 50),
                        new Cart(this, 100, "Wood", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50)
                ))),
                new RoundParams(12, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Coal", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50)
                ))),
                new RoundParams(13, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Steel", 1f, 50),
                        new Cart(this, 100, "Wood", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50)
                ))),
                new RoundParams(14, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 50),
                        new Cart(this, 100, "Wood", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50)
                ))),
                new RoundParams(15, 10f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Wood", 1f, 50),
                        new Cart(this, 100, "Water", 1f, 50),
                        new Cart(this, 100, "Steel", 1f, 50),
                        new Cart(this, 100, "Food", 1f, 50)
                ))),
        };

        RoundParams[] hardRoundParamsArray = {
                new RoundParams(1, 9f, "", new ArrayList<>(List.of(
                        new Cart(this, 100, "Wood", 0.5f, 40)
                ))),
                new RoundParams(2, 9f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Wood", 1f, 40),
                        new Cart(this, 100, "Wood", 1f, 40)
                ))),
                new RoundParams(3, 9f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Steel", 1f, 40),
                        new Cart(this, 100, "Water", 1f, 40)
                ))),
                new RoundParams(4, 9f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Steel", 1f, 40),
                        new Cart(this, 100, "Water", 1f, 40),
                        new Cart(this, 100, "Coal", 1f, 40)
                ))),

                new RoundParams(5, 8.7f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Coal", 1f, 40),
                        new Cart(this, 100, "Coal", 1f, 40),
                        new Cart(this, 100, "Coal", 1f, 40)
                        ))),

                new RoundParams(6, 8.7f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 40),
                        new Cart(this, 100, "Food", 1f, 40),
                        new Cart(this, 100, "Wood", 1f, 40)
                ))),

                new RoundParams(7, 8.7f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 40),
                        new Cart(this, 100, "Coal", 1f, 40),
                        new Cart(this, 100, "Food", 1f, 40),
                        new Cart(this, 100, "Steel", 1f, 40)
                ))),

                new RoundParams(8, 8.7f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 40),
                        new Cart(this, 100, "Water", 1f, 40),
                        new Cart(this, 100, "Food", 1f, 40),
                        new Cart(this, 100, "Food", 1f, 40)
                ))),

                new RoundParams(9, 8.7f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Steel", 1f, 40),
                        new Cart(this, 100, "Steel", 1f, 40),
                        new Cart(this, 100, "Food", 1f, 40),
                        new Cart(this, 100, "Steel", 1f, 40)))),

                new RoundParams(10, 8.5f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 40),
                        new Cart(this, 100, "Steel", 1f, 40),
                        new Cart(this, 100, "Food", 1f, 40)
                        ))),

                new RoundParams(11, 8.5f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 40),
                        new Cart(this, 100, "Coal", 1f, 40),
                        new Cart(this, 100, "Wood", 1f, 40),
                        new Cart(this, 100, "Food", 1f, 40)
                ))),

                new RoundParams(12, 8f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Coal", 1f, 40),
                        new Cart(this, 100, "Coal", 1f, 40),
                        new Cart(this, 100, "Food", 1f, 40)
                ))),

                new RoundParams(13, 8f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Coal", 1f, 40),
                        new Cart(this, 100, "Coal", 1f, 40),
                        new Cart(this, 100, "Coal", 1f, 40)
                ))),

                new RoundParams(14, 8f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Water", 1f, 40),
                        new Cart(this, 100, "Food", 1f, 40),
                        new Cart(this, 100, "Steel", 1f, 40),
                        new Cart(this, 100, "Coal", 1f, 40)))),

                new RoundParams(15, 8f, "", new ArrayList<>(Arrays.asList(
                        new Cart(this, 100, "Wood", 1f, 40),
                        new Cart(this, 100, "Water", 1f, 40),
                        new Cart(this, 100, "Food", 1f, 40),
                        new Cart(this, 100, "Steel", 1f, 40),
                        new Cart(this, 100, "Coal", 1f, 40)))),
        };

        for (RoundParams easyRoundParams : easyRoundParamsArray) {
            Round round = roundService.createRound(
                    easyRoundParams.getRoundNumber(), easyRoundParams.getMapLength(), easyRoundParams.getMapModifier(), easyRoundParams.getCarts()
            );
            easyRounds.put(easyRoundParams.getRoundNumber(), round);
        }

        for (RoundParams hardRoundParams : hardRoundParamsArray) {
            Round round = roundService.createRound(
                    hardRoundParams.getRoundNumber(), hardRoundParams.getMapLength(), hardRoundParams.getMapModifier(), hardRoundParams.getCarts()
            );
            hardRounds.put(hardRoundParams.getRoundNumber(), round);
        }

    }

    /**
     * Method that resets the game state
     * Enables clearance mode so that listeners don't activate, resets rounds,
     * empties lists of carts and towers, ensures timeline is stopped, and launches the main screen again
     */
    public void resetGameState(){
        hasWon = false;
        clearanceMode = true; // so that listeners do not activate
        currentRound = 0;
        setRemainingRounds();
        observableCarts.clear();
        playerInfoService.resetPlayerState();
        resetHardRounds();
        resetEasyRounds();
        if (timeline != null) {
            timeline.stop();
        }
        clearScreen.run();
        launchMainScreen();
        hardRounds = null;
        easyRounds = null;
        clearanceMode = false;

    }

    /**
     * Method to reset the hard rounds map
     */
    private void resetHardRounds() {
        for (Map.Entry<Integer, Round> entry : hardRounds.entrySet()) {
            Round round = entry.getValue();
            roundService.resetRound(round);
        }
    }
    /**
     * Method to reset the easy rounds map
     */
    private void resetEasyRounds() {
        for (Map.Entry<Integer, Round> entry : easyRounds.entrySet()) {
            Round round = entry.getValue();
            roundService.resetRound(round);
        }
    }

    /**
     * Method to create mock dependencies for testing purposes
     * @return created test game manager
     */
    public static GameManager createTestInstance(){
        return new GameManager(
                new Consumer<GameManager>() {
                    @Override
                    public void accept(GameManager gameManager) {

                    }
                },
                new Consumer<GameManager>() {
                    @Override
                    public void accept(GameManager gameManager) {

                    }
                },
                new Consumer<GameManager>() {
                    @Override
                    public void accept(GameManager gameManager) {

                    }
                },
                new Consumer<GameManager>() {
                    @Override
                    public void accept(GameManager gameManager) {

                    }
                },
                new Consumer<GameManager>() {
                    @Override
                    public void accept(GameManager gameManager) {

                    }
                },
                new Consumer<GameManager>() {
                    @Override
                    public void accept(GameManager gameManager) {

                    }
                },
                new Runnable() {
                    @Override
                    public void run() {

                    }
                }
        );
    }
}