package seng201.team0.models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import seng201.team0.models.items.Upgrades.*;
import seng201.team0.models.items.towers.Tower;

import java.util.ArrayList;
import java.util.Iterator;


/**
 * Class to keep track of player info
 */
public class PlayerInfo {
    /**
     * The players chosen name. Defaults to null.
     */
    private String name = null;

    /**
     * Players chose difficulty. By default, will be set to easy
     */
    private String difficulty = "Easy";

    /** An ArrayList containing all the towers the player has  */
    private final ArrayList<Tower> playerTowers = new ArrayList<>();

    /** An ArrayList containing the players main towers     */
    private final ArrayList<Tower> mainPlayerTowers = new ArrayList<>();

    /** An ArrayList containing the player's owned upgrades*/
    private final ArrayList<Upgrade> playerUpgrades = new ArrayList<>();

    /** Integer to store the number of rounds player will pick */
    private int rounds;

    /** Property for storing the money the player owns */
    private final IntegerProperty money = new SimpleIntegerProperty(600);
    /** Variable that holds the total money earned throughout the game to be displayed at the end */
    private Integer totalMoneyEarned = 0;

    /**
     * Constructor for PlayerInfo. Adds a listener to amend totalMoneyEarned based off changes to money.
     */
    public PlayerInfo() {

        money.addListener((observable, oldValue, newValue) -> {
            int difference = newValue.intValue() - oldValue.intValue();
            if (difference > 0) {
                totalMoneyEarned += difference;
            }
        });
    }

    /**
     * Gets the total money the player has earned
     * @return      returns totalMoneyEarned
     */

    public int getTotalMoneyEarned(){
        return totalMoneyEarned;
    }

    /**
     * Sets Player's chosen name
     * @param tempName      this is the inputted name
     */
    public void setName(String tempName){
        this.name = tempName;
    }

    /**
     * Adds a tower to player's Arraylist of towers. Throws an exception if adding more than 10 towers.
     * @param tower Tower object to be added to player
     */
    public void addTower(Tower tower) {
        if (playerTowers.size() >= 10) {
            throw new IllegalStateException("Maximum number of towers reached");
        }
        playerTowers.add(tower);
    }


    /**
     * Adds all player picked towers to the main tower array
     * @param playerPickedTowers        Towers that the player has picked to play with
     */
    public void setMainPlayerTowers(ArrayList<Tower> playerPickedTowers){
        mainPlayerTowers.clear();
        if (playerPickedTowers.isEmpty()) {
            Iterator<Tower> iterator = this.playerTowers.iterator();
            while (mainPlayerTowers.size() < 5 && iterator.hasNext()) {
                mainPlayerTowers.add(iterator.next());
            }
        }
        else {
            for (Tower tower : playerPickedTowers) {
                if (mainPlayerTowers.size() < 5) {
                    mainPlayerTowers.add(tower);
                }
            }
        }
    }

    /**
     * Get main player towers
     * @return      Returns main player towers
     */
    public ArrayList<Tower> getMainPlayerTowers(){
        return this.mainPlayerTowers;
    }
    /** Adds an upgrade to playerUpgrades */
    public void addUpgrade(Upgrade upgrade){ playerUpgrades.add(upgrade);}


    /**
     * Removes an upgrade of type ChangeResource from playerUpgrades
     */
    public void removeChangeResourceUpgrade(){
        int i = 0;
        while (i <= playerUpgrades.size()){
            Upgrade upgrade = playerUpgrades.get(i);
            if (upgrade instanceof ChangeResource){
            playerUpgrades.remove(upgrade);
            break;
            }
            i++;
        }
    }

    /**
     * Removes an upgrade of type IncreaseResource from playerUpgrades
     */
    public void removeIncreaseResourceUpgrade(){
        int i = 0;
        while (i <= playerUpgrades.size()){
            Upgrade upgrade = playerUpgrades.get(i);
            if (upgrade instanceof IncreaseResource){
                playerUpgrades.remove(upgrade);
                break;
            }
            i++;
        }
    }


    /**
     * Removes an upgrade of type LevelIncrease from playerUpgrades
     */
    public void removeLevelIncreaseUpgrade(){
        int i = 0;
        while (i <= playerUpgrades.size()){
            Upgrade upgrade = playerUpgrades.get(i);
            if (upgrade instanceof LevelIncrease){
                playerUpgrades.remove(upgrade);
                break;
            }
            i++;
        }
    }

    /**
     * Removes an upgrade of type FixTower from playerUpgrades
     */
    public void removeFixTowerUpgrade(){
        int i = 0;
        while (i <= playerUpgrades.size()){
            Upgrade upgrade = playerUpgrades.get(i);
            if (upgrade instanceof FixTower){
                playerUpgrades.remove(upgrade);
                break;
            }
            i++;
        }
    }

    /**
     * Removes an upgrade of type ReloadingSpeedIncrease from playerUpgrades
     */

    public void removeReloadingSpeedIncreaseUpgrade(){
        int i = 0;
        while (i <= playerUpgrades.size()){
            Upgrade upgrade = playerUpgrades.get(i);
            if (upgrade instanceof ReloadingSpeedIncrease){
                playerUpgrades.remove(upgrade);
                break;
            }
            i++;
        }
    }
    /**
     * Gets player's Arraylist of towers
     * @return      returns Towers Arraylist attribute
     */
    public ArrayList<Tower> getPlayerTowers() {
        return playerTowers;
    }


    /**
     * Method to get player's upgrades
     * @return      returns ArrayList of player upgrades
     */
    public ArrayList<Upgrade> getPlayerUpgrades() {return playerUpgrades;}
    /**
     * Method to get players name
     * @return      returns name of object
     */
    public String getName(){
        return this.name;
    }

    /**
     * Sets the difficulty of the game
     * @param tempDifficulty        user input for the difficulty of the game
     */
    public void setDifficulty(String tempDifficulty){
        difficulty = tempDifficulty;
    }

    /**
     * gets difficulty of the game
     * @return      returns difficulty
     */
    public String getDifficulty(){
        return this.difficulty;
    }

    /**
     * Sets the amount of rounds
     * @param rounds        The amount of rounds to be set to
     */
    public void setRounds(int rounds){this.rounds = rounds;}

    /**
     * Gets the amount of rounds
     * @return      Returns the current amount of rounds picked
     */
    public int getRounds(){ return rounds;}


    /**
     * Retrieves the IntegerProperty representing the amount of money.
     * This method allows external classes to observe changes to the money value.
     * @return The IntegerProperty object representing the money.
     */
    public final IntegerProperty moneyProperty() {
        return this.money;
    }


    /**
     * Gets the player's money
     * @return      Returns money
     */
    public final int getMoney() {
        return this.money.get();
    }

    /**
     * Sets players money
     * @param money     money to set player money to
     */
    public final void setMoney(int money) {
        this.money.set(money);
    }


    /**
     * Resets player attributes after a game is over.
     */
    public void resetPlayerState(){
        difficulty = "Easy";
        playerTowers.clear();
        mainPlayerTowers.clear();
        playerUpgrades.clear();
        rounds = 0;
        money.set(600);
        totalMoneyEarned = 0;
    }
}
