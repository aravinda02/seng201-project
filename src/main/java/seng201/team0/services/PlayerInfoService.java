package seng201.team0.services;

import seng201.team0.models.PlayerInfo;
import seng201.team0.models.items.Upgrades.*;
import seng201.team0.models.items.towers.Tower;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Service class to interact with PlayerInfo
 * Call getInstance to initiate it within a class, not new PlayerInfoService()
 * https://www.geeksforgeeks.org/singleton-class-java/
 */
public class PlayerInfoService {

    /** sets an instance of PlayerInfoService */
    private static PlayerInfoService instance = null;

    /** Model of type PlayerInfo to be used to set methods of service */
    private final PlayerInfo playerInfo;

    /** Error message to be displayed if invalid name enterred */
    private final String ERRORMESSAGE = "Name must not include special characters, be between 3 and 15 characters";
    /**
     * Constructor
     */
    public PlayerInfoService() {
        playerInfo = new PlayerInfo(); }
    /**
     * Getter for singular instance of PlayerInfoService
     * Instantiates class if null
     * @return      Returns the instance of PlayerInfoService
     */
    public static synchronized PlayerInfoService getInstance() {
        if (instance == null) {
            instance = new PlayerInfoService();
        }
        return instance;
    }


    /**
     * Sets instance of player info
     * @param newInstance       new instance of playerInfo
     */
    public static void setInstance(PlayerInfoService newInstance){
        instance = newInstance;
    }

    /**
     * Sets Players saved name
     * @param name      Player's chosen name
     * @throws IllegalArgumentException     Name isn't valid exception
     */
    public void setName(String name) throws IllegalArgumentException{
        if (!isValidName(name)){
            throw new IllegalArgumentException(ERRORMESSAGE);
        }
        playerInfo.setName(name);
    }
    /**
     * Checks if name is between 3 and 15 characters, and that there are no special characters
     * @param tempName      this is the inputted name
     * @throws IllegalArgumentException       This exception occurs if the name isn't valid
     */
    public boolean isValidName(String tempName) {
        if (       tempName.length() < 3
                || tempName.length() > 15
                || checkSpecialCharacters(tempName)) {
            return false;
        }
        return true;
    }
    /**
     * Method to check if special characters are in string
     * logic from "https://www.geeksforgeeks.org/java-program-to-check-whether-the-string-consists-of-special-characters/'
     * @param tempName      This is the inputted name
     * @return      True if there are special characters
     */
    private boolean checkSpecialCharacters(String tempName) {

        for (int i = 0; i < tempName.length(); i++) {

            // Checking the character for not being a
            // letter,digit or space
            if (!Character.isLetter(tempName.charAt(i))
                    && !(Character.isWhitespace(tempName.charAt(i)))
                    && !(Character.isDigit(tempName.charAt(i))))
            {
                // Incrementing the counter for spl
                // characters by unity
                return true;

            }
        }
        return false;
    }

    /**
     * Get player name
     * @return      Returns player name
     */
    public String getName() {
        return playerInfo.getName();
    }


    /**
     * Sets player difficulty
     * @param difficulty        Players chosen difficulty
     */
    public void setDifficulty(String difficulty) {playerInfo.setDifficulty(difficulty);}

    /**
     * Gets players chosen difficulty
     * @return      Player difficulty
     */
    public String getDifficulty(){return playerInfo.getDifficulty();}

    /**
     * Adds tower to player inventory
     * @param tower     Tower to be added
     */
    public void addTower(Tower tower) {
        try {
            playerInfo.addTower(tower);
        } catch (IllegalStateException e){
            throw new IllegalStateException();
        }
    }

    /**
     * Method to add upgrade to player inventory
     * @param upgrade       Upgrade to be added
     */
    public void addUpgrade(Upgrade upgrade) {
        playerInfo.addUpgrade(upgrade);
    }

    /**
     * Method to remove an upgrade from player inventory
     * @param upgrade       Upgrade to be removed
     */
    public void removeUpgrade(Upgrade upgrade) {
        if (upgrade instanceof ChangeResource){
            playerInfo.removeChangeResourceUpgrade();
        }
        else if (upgrade instanceof IncreaseResource){
            playerInfo.removeIncreaseResourceUpgrade();
        }
        else if (upgrade instanceof LevelIncrease){
            playerInfo.removeLevelIncreaseUpgrade();
        }
        else if(upgrade instanceof FixTower){
            playerInfo.removeFixTowerUpgrade();
        }
        else if (upgrade instanceof ReloadingSpeedIncrease){
            playerInfo.removeReloadingSpeedIncreaseUpgrade();
        }
    }

    /**
     * Gets players towers
     * @return      Player's arraylist of towers
     */
    public ArrayList<Tower> getTowers() {
        return playerInfo.getPlayerTowers();
    }

    /**
     * Getter for playerUpgrades
     * @return      Returns player upgrades
     */
    public ArrayList<Upgrade> getUpgrades() {
        return playerInfo.getPlayerUpgrades();
    }

    /**
     * Clears the player's list of towers.
     */
    public void cleanPlayerTowers() {
        ArrayList<Tower> playerTowers = playerInfo.getPlayerTowers();
        if (!playerTowers.isEmpty()) {
            playerTowers.clear();
        }
    }

    /**
     * Adds all player picked towers to the main tower array in service class
     * @param playerPickedTowers        Towers that the player has picked to play with
     */
    public void setMainPlayerTowers(ArrayList<Tower> playerPickedTowers){
        playerInfo.setMainPlayerTowers(playerPickedTowers);
    }

    /**
     * Getter for player's main towers
     * @return      Arraylist of player's main towers
     */
    public ArrayList<Tower> getMainPlayerTowers(){
        return playerInfo.getMainPlayerTowers();
    }

    /**
     * Sets the number of rounds to be played
     * @param rounds        The number of rounds to be played
     */
    public void setRounds(int rounds) { playerInfo.setRounds(rounds);}

    /**
     * Gets the number of rounds that are currently to be played
     * @return      Returns the number of rounds to be played
     */
    public int getRounds(){
        return playerInfo.getRounds();
    }

    /**
     * Getter for player money
     * @return      Returns player money
     */
    public int getMoney() { return playerInfo.getMoney();}

    /**
     * Setter for player money
     * @param tempMoney money to be set
     */
    public void setMoney(int tempMoney) { playerInfo.setMoney(tempMoney);}

    /**
     * Method to check if player has enough money to purchase items
     * @param price         Price of the items
     * @return              Boolean true or false for if it can be afforded
     */

    public boolean checkItemAffordability(int price) {
        return !(price > getMoney());
    }

    /**
     * Boolean method to execute logic if player can afford items, and subtract the required money
     * @param price         Price of the purchase
     * @return              True or false for if it could be done
     */
    public boolean makePurchase(int price){
        if (checkItemAffordability(price)) {
            setMoney(getMoney() - price);
            return true;
        }
        return false;
    }

    /**
     * Method to get the Player Info model, for binding usage
     * @return          Instance of PlayerInfo
     */
    public PlayerInfo getPlayerInfo() {
        return playerInfo;
    }

    /**
     * Getter for total money earned
     * @return      Total money earned
     */
    public int getTotalMoneyEarned(){
        return playerInfo.getTotalMoneyEarned();
    }

    /**
     * Method to reset state of Player Info model
     */
    public void resetPlayerState(){
        playerInfo.resetPlayerState();
    }

    /**
     * Method to ensure the player has active towers in their inventory
     * Checks if their main towers array is empty and if so, moves up to 5 of their towers
     * into the main towers array
     */
    public void ensureActiveTowers() {
        List<Tower> ownedTowers = getPlayerInfo().getPlayerTowers();
        List<Tower> activeTowers = getPlayerInfo().getMainPlayerTowers();

        if (activeTowers.isEmpty() && !ownedTowers.isEmpty()) {
            int count = Math.min(ownedTowers.size(), 5);
            for (int i = 0; i < count; i++) {
                activeTowers.add(ownedTowers.get(i));
            }
        }
    }

    /**
     * Gets the count of each upgrade that the player owns. Index 0 corresponds to ChangeResource
     * 1 to IncreaseResource, 2 to LevelIncrease, 3 to FixTower, and 4 to ReloadingSpeedIncrease.
     * @return      Returns Integer array containing the amount of each upgrade the player owns
     */
    public Integer[] getUpgradesCount(){
        Integer[] upgradesCounts = new Integer[5];
        Arrays.fill(upgradesCounts, 0);
        for (Upgrade upgrade: getUpgrades()){
            if (upgrade instanceof ChangeResource) {
                upgradesCounts[0]++;
            }
            else if (upgrade instanceof IncreaseResource) {
                upgradesCounts[1]++;
            }
            else if (upgrade instanceof LevelIncrease) {
                upgradesCounts[2]++;
            }
            else if (upgrade instanceof FixTower) {
                upgradesCounts[3]++;
            }
            else if (upgrade instanceof ReloadingSpeedIncrease) {
                upgradesCounts[4]++;
            }
        }
        return upgradesCounts;
    }
}
