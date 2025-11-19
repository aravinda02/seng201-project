package seng201.team0.gui;


import javafx.collections.SetChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import seng201.team0.services.GameManager;
import seng201.team0.models.items.Item;
import seng201.team0.models.items.Upgrades.*;
import seng201.team0.models.items.towers.*;
import seng201.team0.models.Round;
import seng201.team0.services.PlayerInfoService;
import seng201.team0.services.RoundService;

import java.util.*;

/**
 * Controller for the before_round.fxml scene
 * Contains UI logic for shop, inventory, renaming towers, displaying tower information,
 * using an upgrade, displaying round information, starting the game
 */
public class BeforeRoundController extends BaseController {


    /** Labels for all referenced labels within BeforeRoundController */
    @FXML
    private Label currentRoundDisplay, remainingRoundsDisplay, moneyDisplay,
            changeResourceLabel, increaseResourceLabel, levelIncreaseLabel, fixTowerLabel, reloadingSpeedIncreaseLabel,
            roundInfo, roundInfo1,
            woodPriceLabel, waterPriceLabel, steelPriceLabel, foodPriceLabel, coalPriceLabel,
            changeResourcePriceLabel, increaseResourcePriceLabel, increaseLevelPriceLabel, increaseReloadPriceLabel,
            increaseAmountText,
            fixTower,
            purchaseError,
            towerBreakLabel,
            upgradeErrorLabel,
            errorLabelRenameTowerTooLong,
            errorLabelRenameTowerEmpty,
            errorTooManyTowerLabel, towerPriceLabel1,towerPriceLabel2, towerPriceLabel3, towerPriceLabel4, towerPriceLabel5,
            towerPriceLabel6, towerPriceLabel7, towerPriceLabel8, towerPriceLabel9, towerPriceLabel10, totalAmountReceivedLabel,
            errorLabelInventoryDisplay, towerStatusLabel;



    /** Pane for tooltipContainer */
    @FXML
    private Pane tooltipContainer;

    /** Buttons to confirm purchase within shop scene*/
    @FXML
    private Button confirmPurchaseButton;

    /** Buttons for the changeResourceUpgrade scene */
    @FXML
    private Button coalButton, foodButton, steelButton, waterButton, woodButton;
    /** Buttons for easy and hard difficulties */
    @FXML
    private Button easyButton, hardButton;

    /** All displays used in before_round.fxml */
    @FXML
    private AnchorPane shopDisplay, inventoryDisplay, useUpgradeDisplay, changeResourceDisplay, increaseResourceAmountDisplay,
            renameTowersDisplay, beforeRoundDifficultyPane, sellDisplay, checkStatsDisplay;

    /** All purchasable upgrade buttons in the shop screen */
    @FXML
    private CheckBox woodTowerPurchase, waterTowerPurchase, steelTowerPurchase, foodTowerPurchase,
            coalTowerPurchase, changeResourcePurchase, increaseResourcePurchase,
            increaseLevelPurchase, increaseReloadSpeedPurchase, fixTowerPurchase;

    /** All checkboxes corresponding to a tower in the inventory screen */

    @FXML
    private CheckBox tower1, tower2, tower3, tower4, tower5, tower6, tower7, tower8, tower9, tower10;

    /** All player upgrades usable in the player inventory screen */

    @FXML
    private CheckBox changeResourceUpgrade, increaseResourceUpgrade, levelIncreaseUpgrade, fixTowerUpgrade,
            reloadingSpeedIncreaseUpgrade;

    /** All upgradable towers in the upgrade towers scene */
    @FXML
    private CheckBox upgradeTower1, upgradeTower2, upgradeTower3, upgradeTower4, upgradeTower5, upgradeTower6,
            upgradeTower7, upgradeTower8, upgradeTower9, upgradeTower10;

    /**
     * All buttons to be used in the renameTowers display
     */
    @FXML
    private Button renameTower1, renameTower2, renameTower3, renameTower4, renameTower5, renameTower6,
            renameTower7, renameTower8, renameTower9, renameTower10;

    /**
     * Text field used for user input in renameTowersField
     */
    @FXML
    private TextField renameTowersField;

    /**
     * All buttons used within sellDisplay
     */
    @FXML
    private Button sellTower1, sellTower2, sellTower3, sellTower4, sellTower5, sellTower6, sellTower7,
            sellTower8, sellTower9, sellTower10, sellChangeResourceButton, sellIncreaseResourceButton,
            sellLevelIncreaseButton, sellReloadingSpeedIncreaseButton, sellFixTowerButton, confirmSaleButton,
            upgradeToBeSold, towerToBeSold;

    /**
     * All buttons used within the checkStatsDisplay
     */
    @FXML
    private Button checkStats1, checkStats2, checkStats3, checkStats4, checkStats5,
    checkStats6, checkStats7, checkStats8, checkStats9, checkStats10;


    /**
     * All labels used within the checkStatsDisplay
     */
    @FXML
    private Label towerNameLabel, towerResourceLabel, towerReloadingSpeedLabel, towerResourceAmountLabel, towerLevelLabel;

    /** Arraylist of all tower buttons in sellDisplay */
    private final ArrayList<Button> sellTowerButtons = new ArrayList<>();

    /** Array list of all tower buttons in renameTowersDisplay */
    private final ArrayList<Button> renameTowerButtons = new ArrayList<>();

    /** Manager to store and access player data */
    private final GameManager gameManager;

    /** Service class playerInfoService to store and access player data */
    private PlayerInfoService playerInfoService;

    /** HashMap mapping each purchasable tower to a checkbox for usage in the
     * shop screen*/
    private final Map<CheckBox, Item> towerShopMap = new HashMap<>();

    /** HashMap mapping each player tower to a checkbox for usage in the
     * inventory screen*/
    private final Map<CheckBox, Tower> towerInventoryMap = new HashMap<>();

    /** HashMap mapping each player upgrade to a checkbox for usage in the
     * inventory screen*/
    private final Map<CheckBox, Integer> upgradesInventoryMap = new HashMap<>();

    /** HashMap mapping each player tower to a checkbox for usage in the
     * upgrades screen*/
    private final Map<CheckBox, Tower> upgradesTowerMap = new HashMap<>();

    /** Hashmap mapping each tower to a button in the renameTowers display */
    private final Map<Button, Tower> renameTowerMap = new HashMap<>();

    /** ArrayList of all upgrade buttons in sellDisplay */
    private final ArrayList<Button> sellUpgradeButtons = new ArrayList<>();

    /** Map each tower to a button in sellDisplay */
    private final Map<Button, Tower> sellTowerMap = new HashMap<>();

    /** Map each upgrade to a button in sellDisplay */
    private final Map<Button, Integer> sellUpgradesMap = new HashMap<>();
    /** Hashmap mapping each tower to a button in the checkStatsDisplay */
    private final HashMap<Button, Tower> checkStatsMap = new HashMap<>();

    /** Arraylist to store all buttons in checkStatsDisplay */
    private final ArrayList<Button> checkStatsButtons = new ArrayList<>();

    /** CheckBoxGroup to be used in shopDisplay */
    private final CheckBoxGroup shopGroup;

    /** CheckBoxGroup to be used in inventoryDisplay */
    private final CheckBoxGroup inventoryGroup;

    /** CheckBoxGroup to be used in useUpgradesDisplay for the upgrades */
    private final CheckBoxGroup upgradesGroup;

    /** CheckBoxGroup to be used in useUpgradesDisplay for the towers */
    private final CheckBoxGroup upgradesTowerGroup;

    /** String to store info for the upcoming round */
    private final String upcomingRoundInformation = "UPCOMING ROUND:";

    /**
     * Tower that will be upgraded in the useUpgrades display */
    private Tower towerToBeUpgrade = null;

    /** Constructor */
    public BeforeRoundController(GameManager gameManager){
        this.gameManager = gameManager;
        shopGroup = createCheckBoxGroup();
        inventoryGroup = createCheckBoxGroup();
        upgradesGroup = createCheckBoxGroup();
        upgradesTowerGroup = createCheckBoxGroup();
    }

    /**
     * Method called on the initialization of the scene
     * Calls all the update methods.
     */
    @FXML
    public void initialize() {
        playerInfoService = PlayerInfoService.getInstance();
        updateRoundInformation();
        initializeShop();
        initializeInventory();
        initializeUseUpgrade();
        tooltipContainer.setOnMouseEntered(event -> increaseResourceAmountDisplay.setVisible(true));
        tooltipContainer.setOnMouseExited(event -> increaseResourceAmountDisplay.setVisible(false));
        showDifficultyPane();
    }

    /**
     * Method that updates calls the methods to update different parts of round information
     */
    public void updateRoundInformation(){
        updateCurrentRound();
        updateRemainRounds();
        updateMoney();
        updateRoundInfoLabel();
        updateTowerBreakLabel();
    }

    /**
     * Sets the display for what round the player is currently at
     */
    public void updateCurrentRound(){
        currentRoundDisplay.setText("Current round: " + gameManager.getCurrentRound());
    }

    /**
     * Updates the towerBreakLabel with each tower
     */
    public void updateTowerBreakLabel(){
        String labelString = "These towers are broken:";
        for (Tower tower: playerInfoService.getTowers()){
            if(tower.getIsTowerBroken()){
                labelString += " " + tower.getTowerName();
            }
        }
        if (labelString.equals("These towers are broken:")){
            labelString = "No towers are broken... yet!";
        }
        towerBreakLabel.setText(labelString);
    }

    /**
     * Shows the difficulty pane if current round isn't the first
     **/
    public void showDifficultyPane(){
        if(gameManager.getCurrentRound() != 1){
            beforeRoundDifficultyPane.setVisible(true);
            if (playerInfoService.getDifficulty().equals("Easy")){
                easyButton.setDisable(true);
                hardButton.setDisable(false);
            }
            else{
                easyButton.setDisable(false);
                hardButton.setDisable(true);
            }
        }
        else{
            beforeRoundDifficultyPane.setVisible(false);
        }
    }

    /**
     * Action to go through when a difficulty button is clicked. Changes player difficulty.
     */
    public void onDifficultyClicked(ActionEvent event){
        Button clickedButton = (Button) event.getSource();
        if (clickedButton == easyButton){
            playerInfoService.setDifficulty("Easy");
            updateRoundInformation();
            easyButton.setDisable(true);
            hardButton.setDisable(false);
        }
        else{
            playerInfoService.setDifficulty("Hard");
            updateRoundInformation();
            easyButton.setDisable(false);
            hardButton.setDisable(true);
        }
    }

    /**
     * Sets the display for what round the player has to go
     */
    public void updateRemainRounds() { remainingRoundsDisplay.setText("Remaining Rounds: " + gameManager.getRemainingRounds());}

    /**
     * Sets the display for how much money the player has
     */
    public void updateMoney() { moneyDisplay.setText("Money: $" + playerInfoService.getMoney());}

    /**
     * Method that sets the text of the increase resource amount label to how much the item increases
     * resources by
     */
    public void updateIncreaseAmount(){
        IncreaseResource increaseResource = (IncreaseResource) towerShopMap.get(increaseResourcePurchase);

        increaseAmountText.setText("Increase Amount: " + increaseResource.getIncreaseResourceAmount());
    }

    /**
     * Turns the anchor plane for shop on so that it can be seen and interacted with.
     */
    @FXML
    public void onShopClicked(){
        shopDisplay.setVisible(true);
    }

    /**
     * Turns the anchor plane for the shop off so that the buttons behind it can be seen and interacted with
     */
    @FXML
    public void onShopCloseClicked(){
        shopDisplay.setVisible(false);
    }

    /**
     * Turns the anchor plane for the inventory on so that the buttons in it can be seen and interacted with
     */
    @FXML
    public void onInventoryClicked(){inventoryDisplay.setVisible(true);
    }

    /**
     * Turns the anchor plane for the inventory off so that the buttons behind it can be seen and interacted with
     */
    @FXML
    public void onInventoryCloseClicked(){
        inventoryDisplay.setVisible(false);
    }

    /**
     * Method that initializes the shop, that holds all the methods that need to be called for it to work
     */
    public void initializeShop() {
        configureTowerShopMap();
        turnOffAllCheckBoxesInMap(towerShopMap);
        configureAllCheckBoxes(towerShopMap, shopGroup);
        confirmPurchaseButton.setDisable(true);
        checkSelectedCheckBoxes();
        updatePriceLabels();
        updateIncreaseAmount();
    }

    /**
     * Method that configures the map the shop will use
     */
    public void configureTowerShopMap(){
        Item woodTower = new WoodTower(40);
        Item waterTower = new WaterTower(40);
        Item steelTower = new SteelTower(40);
        Item foodTower = new FoodTower(40);
        Item coalTower = new CoalTower(40);
        Item changeResource = new ChangeResource(101);
        Item increaseResource = new IncreaseResource(5, 102);
        Item increaseLevel = new LevelIncrease(99);
        Item increaseReloadSpeed = new ReloadingSpeedIncrease(0.95f,100);
        Item fixTower = new FixTower(50);

        towerShopMap.put(woodTowerPurchase, woodTower);
        towerShopMap.put(waterTowerPurchase, waterTower);
        towerShopMap.put(steelTowerPurchase, steelTower);
        towerShopMap.put(foodTowerPurchase, foodTower);
        towerShopMap.put(coalTowerPurchase, coalTower);
        towerShopMap.put(changeResourcePurchase,changeResource);
        towerShopMap.put(increaseResourcePurchase,increaseResource);
        towerShopMap.put(increaseLevelPurchase, increaseLevel);
        towerShopMap.put(increaseReloadSpeedPurchase, increaseReloadSpeed);
        towerShopMap.put(fixTowerPurchase, fixTower);
    }

    /**
     * Method that updates all the prices labels to display the price of the corresponding item
     */
    public void updatePriceLabels() {
        updateLabel(woodPriceLabel, woodTowerPurchase);
        updateLabel(waterPriceLabel, waterTowerPurchase);
        updateLabel(steelPriceLabel, steelTowerPurchase);
        updateLabel(foodPriceLabel, foodTowerPurchase);
        updateLabel(coalPriceLabel, coalTowerPurchase);
        updateLabel(changeResourcePriceLabel, changeResourcePurchase);
        updateLabel(increaseResourcePriceLabel, increaseResourcePurchase);
        updateLabel(increaseLevelPriceLabel, increaseLevelPurchase);
        updateLabel(increaseReloadPriceLabel, increaseReloadSpeedPurchase);
        updateLabel(fixTower, fixTowerPurchase);
    }

    /**
     * Helper method to updateLabel that goes through the individual labels, gets the checkbox that it
     * is assigned to, gets the item the checkbox is in a map with, and gets the price of that item.
     * @param label         Price label to be updated
     * @param checkBoxKey   Checkbox that corresponds to the item that the label displays the price of
     */
    private void updateLabel(Label label, CheckBox checkBoxKey) {
        try {
            Item item = towerShopMap.get(checkBoxKey);
            if (item == null) {
            } else {
                label.setText(String.valueOf(item.getPrice()));
            }
        } catch (NullPointerException e) {
        } catch (Exception e) {
        }
    }



    /**
     * Method that on the purchase being confirmed, iterates through the items the player wants to buy,
     * checks if the player can afford it, and if so, makes the purchase
     */
    @FXML
    public void confirmPurchase(){
        Iterator<CheckBox> iterator = shopGroup.selectedCheckBoxes.iterator();
        int totalPrice = 0;
        while (iterator.hasNext()) {
            CheckBox checkBox = iterator.next();
            Item item = towerShopMap.get(checkBox);
            if (item == null){ return;}
            totalPrice += item.getPrice();

        }

        boolean canBuy = playerInfoService.makePurchase(totalPrice);
        updateMoney();
        if (canBuy) {
            addTowersOnPurchase();
            purchaseError.setVisible(false);
        }
        else{
            purchaseError.setVisible(true);
        }

        initializeShop();
        initializeInventory();
    }

    /**
     * Helper method for confirm purchase that iterates through the selected checkboxes and adds them
     * to the player's inventory
     */
    public void addTowersOnPurchase(){
        Iterator<CheckBox> iterator = shopGroup.selectedCheckBoxes.iterator();
        while (iterator.hasNext()) {
            CheckBox checkBox = iterator.next();
            Item item = towerShopMap.get(checkBox);
            if (item == null) {
                return;
            }
            if (item instanceof Upgrade) {
                addUpgrade((Upgrade) item);
            }
            if (item instanceof Tower) {
                Tower towerToAdd = (Tower) item;
                addTower((Tower) item);
                if (playerInfoService.getMainPlayerTowers().size() < 5){
                    playerInfoService.getMainPlayerTowers().add(towerToAdd);
                }
            }
            iterator.remove();
        }
    }

    /**
     * Method that disables and enables the purchase button, depending on if anything is selected to be purchased
     */
    public void checkSelectedCheckBoxes() {
        shopGroup.selectedCheckBoxes.addListener((SetChangeListener<CheckBox>) change -> {
            if (change.wasAdded()){
                confirmPurchaseButton.setDisable(false);
            }
            else if (change.wasRemoved() && shopGroup.selectedCheckBoxes.isEmpty()){
                confirmPurchaseButton.setDisable(true);
            }
        });
    }

    /**
     * Method that adds a tower to the player's inventory
     * @param tower     the tower to be added to the player's inventory
     */
    public void addTower(Tower tower) {
        try {
            playerInfoService.addTower(tower);
        } catch (IllegalStateException e) {
            errorTooManyTowerLabel.setVisible(true);
        }
    }

    /**
     * Method that adds an upgrade item to the player's inventory
     * @param upgrade    the upgrade item to be added to the player's inventory
     */
    public void addUpgrade(Upgrade upgrade){
        playerInfoService.addUpgrade(upgrade);
    }


    /**
     * Initialises the inventory scene
     */
    public void initializeInventory() {
        turnOffAllCheckBoxesInMap(towerInventoryMap);
        configureInventoryTowerMap();
        configureAllCheckBoxes(towerInventoryMap, inventoryGroup);
        displayUpgrades();
        initializeUseUpgrade();
        initializeSellDisplay();
        initializeMainPlayerTowers();
    }

    /**
     * Method to that sets up the player's main tower array
     */
    private void initializeMainPlayerTowers() {
        for (Tower tower : playerInfoService.getTowers()) {
            if (playerInfoService.getMainPlayerTowers().size() < 5 && !playerInfoService.getMainPlayerTowers().contains(tower)) {
                playerInfoService.getMainPlayerTowers().add(tower);
            }
        }
    }

    /**
     * Method that configures the map the inventory will use
     */
    public void configureInventoryTowerMap() {
        ArrayList<CheckBox> towerCheckBoxArray = initializeInventoryCheckBoxArray();
        disableExtraCheckBoxes(towerCheckBoxArray);
        configureActiveTowers(towerCheckBoxArray);
        addChangeListenerToInventoryGroup(towerCheckBoxArray);
    }


    /**
     * Initialises all possible tower checkboxes in the inventory
     * @return      Returns the checkbox array of all possible towers
     */
    private ArrayList<CheckBox> initializeInventoryCheckBoxArray() {
        return new ArrayList<>(Arrays.asList(tower1, tower2, tower3, tower4, tower5, tower6, tower7, tower8, tower9, tower10));
    }


    /**
     * Disables any extra tower checkboxes if the player doesn't have a tower in that checkbox
     * @param towerCheckBoxArray        The current tower checkbox array to be amended if the checkbox is unused
     */
    private void disableExtraCheckBoxes(ArrayList<CheckBox> towerCheckBoxArray) {
        int numTowers = playerInfoService.getTowers().size();
        for (int j = numTowers; j < 10; j++) {
            towerCheckBoxArray.get(j).setText("");
            towerCheckBoxArray.get(j).setDisable(true);
        }
    }

    /**
     *  Configures checkboxes for all the towers in the tower check box array to display
     *  names, enable or disable based on the tower, and be selected if used buy the player
     *
     * @param towerCheckBoxArray Array of checkboxes
     */
    private void configureActiveTowers(ArrayList<CheckBox> towerCheckBoxArray) {
        List<Tower> towers = playerInfoService.getTowers();
        for (int i = 0; i < towers.size(); i++) {
            Tower tower = towers.get(i);
            towerCheckBoxArray.get(i).setText(tower.getTowerName());
            towerCheckBoxArray.get(i).setDisable(false);
            if (tower.getIsTowerBroken()){
                towerCheckBoxArray.get(i).setDisable(true);
            }
            towerInventoryMap.put(towerCheckBoxArray.get(i), tower);
        }
        for (Map.Entry<CheckBox, Tower> entry : towerInventoryMap.entrySet()) {
            Tower tower = entry.getValue();
            if (playerInfoService.getMainPlayerTowers().contains(tower)) {
                entry.getKey().setSelected(true);
            }
        }
    }

    /**
     * Method that updates the round info labels
     */
    public void updateRoundInfoLabel(){
        updateCartTypeInfo();
        updateMapInfoLabel();
    }

    /**
     * Method to execute when confirmMainTowersButton is clicked.
     * Sets mainPlayerTowers to the main towers that the player has picked from the
     * inventory screen
     */
    @FXML
    public void onConfirmMainTowersClicked(){
        errorLabelInventoryDisplay.setVisible(false);
        ArrayList<Tower> mainTowers = new ArrayList<>();
        mainTowers.clear();
        for(CheckBox checkBox: inventoryGroup.selectedCheckBoxes){
            if (checkBox.isSelected()){
                checkBox.setStyle("-fx-text-fill: green;");
                if (!towerInventoryMap.get(checkBox).getIsTowerBroken()) {
                    mainTowers.add(towerInventoryMap.get(checkBox));
                }
                else{
                    errorLabelInventoryDisplay.setVisible(true);
                }
            }
        }
        for (CheckBox checkBox: inventoryGroup.unselectedCheckBoxes){
            checkBox.setStyle("-fx-text-fill: black;");
        }
        playerInfoService.setMainPlayerTowers(mainTowers);
    }

    /**
     * Method that updates the label that displays what cart types will be in the upcoming round
     */
    public void updateCartTypeInfo(){
        int currentRoundNumber = gameManager.getCurrentRound();
        Round currentRound = gameManager.getRounds().get(currentRoundNumber);
        if (currentRound != null) {
            String roundInfoText = upcomingRoundInformation + RoundService.getInstance().makeCartTypeString(currentRound);
            roundInfo.setText(roundInfoText);
        }
        else {
            roundInfo.setText("no info available");
        }
    }

    /**
     * Method that updates the label that displays information about the map for the current round
     */
    public void updateMapInfoLabel(){
        int currentRoundNumber = gameManager.getCurrentRound();
        Round currentRound = gameManager.getRounds().get(currentRoundNumber);
        if (currentRound != null) {
            String mapInfoText = RoundService.getInstance().makeMapInfoString(currentRound);
            roundInfo1.setText(mapInfoText);
        }
        else {
            roundInfo1.setText("no info available");
        }
    }


    /**
     * Method that sets up a listener to check for a change in the selected checkboxes
     * within inventoryGroup. Will disable all checkboxes if 5 towers are picked, else,
     * will enable all remaining checkboxes if checkbox is mapped to a player's tower.
     * @param towerCheckBoxArray    towerCheckBoxArray that maps each Tower to a checkbox in inventory screen
     */
    private void addChangeListenerToInventoryGroup(ArrayList<CheckBox> towerCheckBoxArray) {
        inventoryGroup.selectedCheckBoxes.addListener((SetChangeListener<CheckBox>) change -> {
            int selectedCount = inventoryGroup.selectedCheckBoxes.size();
            if (selectedCount >= 5) {
                for (CheckBox checkBox : towerCheckBoxArray) {
                    if (!checkBox.isSelected()) {
                        checkBox.setDisable(true);
                    }
                }
            } else {
                for (CheckBox checkBox : towerCheckBoxArray) {
                    checkBox.setDisable(false);
                    if (checkBox.getText().strip().isBlank()) {
                        checkBox.setDisable(true);
                    }
                }
            }
        });
    }


    /**
     * Displays player owned upgrades on inventory screen
     */
    private void displayUpgrades(){
        int changeResourceCount = 0, increaseResourceCount = 0, levelIncreaseCount = 0,
                fixTowerCount = 0, reloadingSpeedCount = 0;

        for(Upgrade upgrade: playerInfoService.getUpgrades()){
            if (upgrade instanceof ChangeResource){
                changeResourceCount += 1;
            }
            else if (upgrade instanceof IncreaseResource){
                increaseResourceCount += 1;

            }
            else if (upgrade instanceof LevelIncrease){
                levelIncreaseCount += 1;

            }
            else if (upgrade instanceof FixTower){
                fixTowerCount += 1;
            }
            else if (upgrade instanceof ReloadingSpeedIncrease){
                reloadingSpeedCount += 1;

            }
        }
        ArrayList<Integer> countArrayList = new ArrayList<>();
        countArrayList.add(changeResourceCount);
        countArrayList.add(increaseResourceCount);
        countArrayList.add(levelIncreaseCount);
        countArrayList.add(fixTowerCount);
        countArrayList.add(reloadingSpeedCount);

        setUpgradeLabels(countArrayList);
    }

    /**
     * Sets labels to the corresponding count
     * @param countArrayList        List of all the counts of upgrades
     */
    private void setUpgradeLabels(ArrayList<Integer> countArrayList){
        changeResourceLabel.setText("Change Resource: " + countArrayList.get(0));
        increaseResourceLabel.setText("Increase Resource: " + countArrayList.get(1));
        levelIncreaseLabel.setText("Level Increase: " + countArrayList.get(2));
        fixTowerLabel.setText("Fix Tower: " + countArrayList.get(3));
        reloadingSpeedIncreaseLabel.setText("Reloading Speed Increase: " + countArrayList.get(4));
    }

    /**
     * Method that executes when useUpgradeButton is clicked.
     * sets inventoryDisplay to invisible and useUpgradeDisplay to visible
     */

    public void onUseUpgradeClicked(){
        inventoryDisplay.setVisible(false);
        useUpgradeDisplay.setVisible(true);
    }


    /**
     * Method that executes when sellItemButton is clicked.
     * sets inventoryDisplay to invisible and sellDisplay to visible
     */
    public void onSellItemButtonClicked(){
        inventoryDisplay.setVisible(false);
        sellDisplay.setVisible(true);
        initializeSellDisplay();

    }

    /**
     * Initializes the useUpgrade screen
     */

    public void initializeUseUpgrade() {
        turnOffAllCheckBoxesInMap(upgradesInventoryMap);
        configureAllCheckBoxes(upgradesInventoryMap, upgradesGroup);
        turnOffAllCheckBoxesInMap(upgradesTowerMap);
        configureAllCheckBoxes(upgradesTowerMap, upgradesTowerGroup);
        configureUseUpgradeMap();
    }


    /**
     * Configures the useUpgradeMap to map each relevant checkbox to a player owned
     * tower/upgrade, and disables all unused checkboxes.
     */
    public void configureUseUpgradeMap() {
        ArrayList<CheckBox> towerUpgradeCheckBoxArray = initializeUseUpgradeTowerCheckboxArray();
        disableExtraCheckBoxes(towerUpgradeCheckBoxArray);
        configureActiveTowersUpgradesScene(towerUpgradeCheckBoxArray);
        addChangeListenerToUpgradesTowerGroup(towerUpgradeCheckBoxArray);
        ArrayList<CheckBox> upgradeCheckBoxArray = initializeUseUpgradeUpgradesCheckboxArray();
        configureActiveUpgrades(upgradeCheckBoxArray);
        addChangeListenerToUpgradesGroup(upgradeCheckBoxArray);
    }

    /**
     * Initialises the tower checkbox array to be used within the useUpgrades scene
     * @return      returns the tower checkbox for further usage
     */

    private ArrayList<CheckBox> initializeUseUpgradeTowerCheckboxArray() {
        return new ArrayList<>(Arrays.asList(upgradeTower1, upgradeTower2, upgradeTower3, upgradeTower4,
                upgradeTower5, upgradeTower6, upgradeTower7, upgradeTower8, upgradeTower9, upgradeTower10));
    }

    /**
     * Initialises the upgradeCheckboxArray to be used within the useUpgrades scene
     * @return      returns the upgradesCheckBoxArray for further usage
     */

    private ArrayList<CheckBox> initializeUseUpgradeUpgradesCheckboxArray() {
        return new ArrayList<>(Arrays.asList(changeResourceUpgrade, increaseResourceUpgrade, levelIncreaseUpgrade,
                fixTowerUpgrade, reloadingSpeedIncreaseUpgrade));
    }

    /**
     * Configures all active upgrades within the useUpgrades screen
     * @param upgradeCheckBoxArray      used to configure which upgrades the player owns, and how many of each upgrade
     */
    private void configureActiveUpgrades(ArrayList<CheckBox> upgradeCheckBoxArray){
        Integer[] upgradesCount = playerInfoService.getUpgradesCount();
        configureUpgradesInventoryMap(upgradeCheckBoxArray, upgradesCount);
        setCheckboxLabels(upgradesCount);
        disableUnownedUpgradesCheckboxes(upgradeCheckBoxArray);
    }



    /**
     * Configures each upgrade checkbox to it's corresponding count. Index 0 corresponds to ChangeResource
     * 1 to IncreaseResource, 2 to LevelIncrease, 3 to FixTower, and 4 to ReloadingSpeedIncrease.
     * @param upgradeCheckBoxArray      The checkboxes for each upgrade in the upgrades scene
     * @param upgradesCount     The count of each upgrade the player owns
     */
    private void configureUpgradesInventoryMap(ArrayList<CheckBox> upgradeCheckBoxArray, Integer[] upgradesCount){
        upgradesInventoryMap.put(upgradeCheckBoxArray.get(0), upgradesCount[0]);
        upgradesInventoryMap.put(upgradeCheckBoxArray.get(1), upgradesCount[1]);
        upgradesInventoryMap.put(upgradeCheckBoxArray.get(2), upgradesCount[2]);
        upgradesInventoryMap.put(upgradeCheckBoxArray.get(3), upgradesCount[3]);
        upgradesInventoryMap.put(upgradeCheckBoxArray.get(4), upgradesCount[4]);
    }

    /**
     * Sets the labels for each checkbox
     * @param upgradesCount   The count of each upgrade the player owns.Index 0 corresponds to ChangeResource
     * 1 to IncreaseResource, 2 to LevelIncrease, 3 to FixTower, and 4 to ReloadingSpeedIncrease.
     */
    private void setCheckboxLabels(Integer[] upgradesCount){
        changeResourceUpgrade.setText("Change Resource: " + upgradesCount[0]);
        increaseResourceUpgrade.setText("Increase Resource: " + upgradesCount[1]);
        levelIncreaseUpgrade.setText("Level Increase: " + upgradesCount[2]);
        fixTowerUpgrade.setText("Fix Tower: " + upgradesCount[3]);
        reloadingSpeedIncreaseUpgrade.setText("Reloading Speed Increase: " + upgradesCount[4]);
    }


    /**
     * Configures the containsUpgradesList to check if player owns the particular type of upgrade. True
     * if player does, false if player doesn't
     * @param upgradesCount     The count of each upgrade the player owns.Index 0 corresponds to ChangeResource
     *                          1 to IncreaseResource, 2 to LevelIncrease, 3 to FixTower, and 4 to ReloadingSpeedIncrease.
     * @return      returns the updated containsUpgradesList
     */
    private List<Boolean> configureContainsUpgradesList(Integer[] upgradesCount){
        List<Boolean> containsUpgradesList = new ArrayList<>(Arrays.asList(false, false, false, false, false));
        if (upgradesCount[0] > 0) {
            containsUpgradesList.set(0, true);
        }
        if (upgradesCount[1]  > 0) {
            containsUpgradesList.set(1, true);
        }
        if (upgradesCount[2]  > 0) {
            containsUpgradesList.set(2, true);
        }
        if (upgradesCount[3]  > 0) {
            containsUpgradesList.set(3, true);
        }
        if (upgradesCount[4]  > 0) {
            containsUpgradesList.set(4, true);
        }
        return containsUpgradesList;
    }

    /**
     * Disables any checkboxes corresponding to upgrades that player doesn't own.
     * @param upgradeCheckBoxArray      ArrayList of all the checkboxes corresponding to an upgrade in the Upgrades Scene
     */
    private void disableUnownedUpgradesCheckboxes(ArrayList<CheckBox> upgradeCheckBoxArray){
        List<Boolean> containsUpgradesList = configureContainsUpgradesList(playerInfoService.getUpgradesCount());
        for (int i = 0; i < containsUpgradesList.size(); i++) {
            upgradeCheckBoxArray.get(i).setDisable(!containsUpgradesList.get(i));
        }
    }


    /**
     * Configures active tower checkboxes in the Upgrades screen based off user towers. Disables any
     * towers that aren't owned by the player.
     * @param towerCheckBoxArray        Checkbox array of all 10 potential towers
     */
    private void configureActiveTowersUpgradesScene(ArrayList<CheckBox> towerCheckBoxArray) {
        List<Tower> towers = playerInfoService.getTowers();
        for (int i = 0; i < towers.size(); i++) {
            Tower tower = towers.get(i);
            towerCheckBoxArray.get(i).setText(tower.getTowerName());
            towerCheckBoxArray.get(i).setDisable(false);
            upgradesTowerMap.put(towerCheckBoxArray.get(i), tower);
        }
        for (int i = towers.size(); i < 10; i++){
            towerCheckBoxArray.get(i).setDisable(true);
        }
    }

    /**
     * Method to check for a change in whether an upgrade is selected or not. If an upgrade checkbox is selected
     * all other checkboxes will be disabled. If the checkbox is the unselected, all checkboxes will be enabled again
     * @param upgradeCheckBoxArray      Array of checkboxes corresponding to each upgrade
     */

    private void addChangeListenerToUpgradesGroup(ArrayList<CheckBox> upgradeCheckBoxArray) {
        List<Boolean> containsList = configureContainsUpgradesList(playerInfoService.getUpgradesCount());
        upgradesGroup.selectedCheckBoxes.addListener((SetChangeListener<CheckBox>) change -> {
            int selectedCount = upgradesGroup.selectedCheckBoxes.size();
            if (selectedCount >= 1) {
                for (CheckBox checkBox : upgradeCheckBoxArray) {
                    checkBox.setDisable(!checkBox.isSelected());
                }
            }
            else {
                for (int i = 0; i < upgradeCheckBoxArray.size(); i++) {
                    CheckBox checkBox = upgradeCheckBoxArray.get(i);
                    checkBox.setDisable(!containsList.get(i));
                }
            }
        });
    }

    /**
     * Method to check for a change in whether a tower is selected or not. If a tower checkbox is selected
     * all other checkboxes will be disabled. If the checkbox is the unselected, all checkboxes will be enabled again
     * @param towerCheckBoxArray        Array for each checkbox corresponding to a player owned array
     */

    private void addChangeListenerToUpgradesTowerGroup(ArrayList<CheckBox> towerCheckBoxArray) {
        upgradesTowerGroup.selectedCheckBoxes.addListener((SetChangeListener<CheckBox>) change -> {
            int selectedCount = upgradesTowerGroup.selectedCheckBoxes.size();
            if (selectedCount >= 1) {
                for (CheckBox checkBox : towerCheckBoxArray) {
                    if (!checkBox.isSelected()) {
                        checkBox.setDisable(true);
                    }
                    else{
                        towerToBeUpgrade = upgradesTowerMap.get(checkBox);
                    }
                }
            }
            else {
                for (CheckBox checkBox : towerCheckBoxArray) {
                    checkBox.setDisable(false);
                }}
        });
    }

    /**
     * Initializer for the changResource scene
     */
    @FXML
    public void initializeChangeResourceScreen(){
        disableResourceButton();
    }

    /**
     * Method to disable button if tower to be upgraded is already a type
     * of the resource corresponding to that button.
     */
    @FXML
    private void disableResourceButton(){
        enableAllResourceButtons();
        Iterator<CheckBox> iterator = upgradesTowerGroup.selectedCheckBoxes.iterator();
        CheckBox towerCheckBox = iterator.next();
        Tower towerToBeUpgraded = upgradesTowerMap.get(towerCheckBox);
        if (towerToBeUpgraded instanceof CoalTower){
            coalButton.setDisable(true);
        }
        else if(towerToBeUpgraded instanceof FoodTower){
            foodButton.setDisable(true);
        }
        else if(towerToBeUpgraded instanceof SteelTower){
            steelButton.setDisable(true);
        }
        else if(towerToBeUpgraded instanceof WaterTower){
            waterButton.setDisable(true);
        }
        else if(towerToBeUpgraded instanceof WoodTower){
            woodButton.setDisable(true);
        }
    }

    /**
     * Enables all the buttons in the changeResource display
     */
    private void enableAllResourceButtons(){
        coalButton.setDisable(false);
        foodButton.setDisable(false);
        steelButton.setDisable(false);
        waterButton.setDisable(false);
        woodButton.setDisable(false);
    }

    /**
     * Method to be called when resourceButton is clicked. Will remove the current tower
     * and add in a new tower with identical stats, with a differing resource, which will be
     * set based on the user's selected button
     * @param event     Event that occurs when user picks a button
     */
    @FXML
    private void onResourceButtonClicked(ActionEvent event) {
        int i = 0;
        while (i < playerInfoService.getUpgrades().size()) {
            Upgrade currentUpgrade = playerInfoService.getUpgrades().get(i);
            if (currentUpgrade instanceof ChangeResource) {
                break;
            }
        i++;
        }
        if (towerToBeUpgrade != null) {
            Button button = (Button) event.getSource();
            ArrayList<Tower> copyMainPlayerTowers = new ArrayList<>(playerInfoService.getMainPlayerTowers());
            for(Tower tower: copyMainPlayerTowers){
                if (tower == towerToBeUpgrade){
                    playerInfoService.getMainPlayerTowers().remove(tower);
                }
            }
            playerInfoService.getTowers().remove(towerToBeUpgrade);
            changeTowerResource(button, towerToBeUpgrade);
        }
        changeResourceDisplay.setVisible(false);
        inventoryDisplay.setVisible(true);
        initializeUseUpgrade();
        initializeInventory();
    }

    /**
     * "Changes" a tower's resource by creating a new tower with desired resource and
     * setting new tower's attributes to the old tower's attributes
     * @param button        button that user presses to change the tower's resource type
     * @param towerToBeUpgraded     tower that the user chooses for the purpose of changing its resource
     */

    private void changeTowerResource(Button button, Tower towerToBeUpgraded){
        List<String> defaultNames = new ArrayList<>();
        defaultNames.add("Coal");
        defaultNames.add("Steel");
        defaultNames.add("Water");
        defaultNames.add("Food");
        defaultNames.add("Wood");
        if (button == coalButton) {
            Tower changedResourceTower = new CoalTower();
            if (!defaultNames.contains(towerToBeUpgraded.getTowerName())) {
                changedResourceTower.setName(towerToBeUpgraded.getTowerName());
            }
            changedResourceTower.setInitialResourceAmount(towerToBeUpgraded.getResourceAmount());
            changedResourceTower.setInitialReloadingSpeed(towerToBeUpgraded.getReloadingSpeed());
            changedResourceTower.setInitialLevel(towerToBeUpgraded.getLevel());
            playerInfoService.getTowers().add(changedResourceTower);
        } else if (button == foodButton) {
            Tower changedResourceTower = new FoodTower();
            if (!defaultNames.contains(towerToBeUpgraded.getTowerName())) {
                changedResourceTower.setName(towerToBeUpgraded.getTowerName());
            }
            changedResourceTower.setInitialResourceAmount(towerToBeUpgraded.getResourceAmount());
            changedResourceTower.setInitialReloadingSpeed(towerToBeUpgraded.getReloadingSpeed());
            changedResourceTower.setInitialLevel(towerToBeUpgraded.getLevel());
            playerInfoService.getTowers().add(changedResourceTower);
        } else if (button == steelButton) {
            Tower changedResourceTower = new SteelTower();
            if (!defaultNames.contains(towerToBeUpgraded.getTowerName())) {
                changedResourceTower.setName(towerToBeUpgraded.getTowerName());
            }
            changedResourceTower.setInitialResourceAmount(towerToBeUpgraded.getResourceAmount());
            changedResourceTower.setInitialReloadingSpeed(towerToBeUpgraded.getReloadingSpeed());
            changedResourceTower.setInitialLevel(towerToBeUpgraded.getLevel());
            playerInfoService.getTowers().add(changedResourceTower);
        } else if (button == waterButton) {
            Tower changedResourceTower = new WaterTower();
            if (!defaultNames.contains(towerToBeUpgraded.getTowerName())) {
                changedResourceTower.setName(towerToBeUpgraded.getTowerName());
            }
            changedResourceTower.setInitialResourceAmount(towerToBeUpgraded.getResourceAmount());
            changedResourceTower.setInitialReloadingSpeed(towerToBeUpgraded.getReloadingSpeed());
            changedResourceTower.setInitialLevel(towerToBeUpgraded.getLevel());
            playerInfoService.getTowers().add(changedResourceTower);
        } else if (button == woodButton) {
            Tower changedResourceTower = new WoodTower();
            if (!defaultNames.contains(towerToBeUpgraded.getTowerName())) {
                changedResourceTower.setName(towerToBeUpgraded.getTowerName());
            }
            changedResourceTower.setInitialResourceAmount(towerToBeUpgraded.getResourceAmount());
            changedResourceTower.setInitialReloadingSpeed(towerToBeUpgraded.getReloadingSpeed());
            changedResourceTower.setInitialLevel(towerToBeUpgraded.getLevel());
            playerInfoService.getTowers().add(changedResourceTower);
        }

    }




    /**
     * Method to be called when the confirm update button is clicked
     * on the upgrades screen. If upgrade is of type ChangeResource, it
     * brings user to another screen to select the type of resource to change
     * to. Else, upgrade to be applied to selected tower, and string to be printed
     * to showcase what has been done.
     */
    @FXML
    private void onConfirmUpdateClicked(){
        Iterator<CheckBox> iterator = upgradesTowerGroup.selectedCheckBoxes.iterator();
        if (upgradesGroup.selectedCheckBoxes.isEmpty()){
            upgradeErrorLabel.setVisible(true);
        }
        else {
            if (!upgradesTowerGroup.selectedCheckBoxes.isEmpty()) {
                CheckBox towerCheckBox = iterator.next();
                Tower towerToBeUpgraded = upgradesTowerMap.get(towerCheckBox);
                checkCurrentUpgrade(towerToBeUpgraded);
            }
        }
    }

    /**
     * Method to check what the current upgrade selected is. If it is a valid upgrade,
     * upgrade will be applied to tower and removed from inventory.
     * @param towerToBeUpgraded     tower that is picked to be upgraded.
     */

    public void checkCurrentUpgrade(Tower towerToBeUpgraded) {
        Upgrade currentUpgrade;
        for (CheckBox checkBox : upgradesGroup.selectedCheckBoxes) {
            int i = 0;
            while (i < playerInfoService.getUpgrades().size()) {
                currentUpgrade = playerInfoService.getUpgrades().get(i);
                if (isApplicableUpgrade(currentUpgrade, checkBox)) {
                    playerInfoService.getUpgrades().remove(currentUpgrade);
                    applyUpgrade(towerToBeUpgraded, currentUpgrade);
                    break;
                }
                i++;
            }
        }
        initializeUseUpgrade();
        initializeInventory();
    }

    /**
     * method to check what kind of upgrade the checkbox corresponds to.
     * @param upgrade   upgrade that is returned to what type of upgrade the checkbox corresponds to.
     * @param checkBox  the checkbox the player has picked
     * @return      returns true for each corresponding case if upgrade is of that type, false otherwise.
     */

    private boolean isApplicableUpgrade(Upgrade upgrade, CheckBox checkBox) {
        switch (checkBox.getId()) {
            case "changeResourceUpgrade":
                return upgrade instanceof ChangeResource;
            case "increaseResourceUpgrade":
                return upgrade instanceof IncreaseResource;
            case "levelIncreaseUpgrade":
                return upgrade instanceof LevelIncrease;
            case "fixTowerUpgrade":
                return upgrade instanceof FixTower;
            case "reloadingSpeedIncreaseUpgrade":
                return upgrade instanceof ReloadingSpeedIncrease;
            default:
                return false;
        }
    }

    /**
     * Method to apply an upgrade based off what the player has picked. Will print out what the
     * upgrade has done to the tower.
     * @param tower     tower to be upgraded
     * @param upgrade       upgrade to be used in this case.
     */

    private void applyUpgrade(Tower tower, Upgrade upgrade) {
        if (upgrade instanceof ChangeResource) {
            initializeChangeResourceScreen();
            useUpgradeDisplay.setVisible(false);
            changeResourceDisplay.setVisible(true);
        } else if (upgrade instanceof IncreaseResource) {
            tower.applyUpgrade(upgrade);
        } else if (upgrade instanceof LevelIncrease) {
            tower.applyUpgrade(upgrade);
        } else if (upgrade instanceof FixTower) {
            tower.applyUpgrade(upgrade);
        } else if (upgrade instanceof ReloadingSpeedIncrease) {
            tower.applyUpgrade(upgrade);
        }
    }

    /**
     * Method that is called when the close button on the use upgrade scene is clicked
     */
    public void onUseUpgradeCloseClicked(){
        useUpgradeDisplay.setVisible(false);
    }

    /**
     * Method that renames the towers on clicked
     */
    @FXML
    public void onRenameTowersClicked(){
        inventoryDisplay.setVisible(false);
        renameTowersDisplay.setVisible(true);
        initializeRenameTowers();
    }

    /**
     * Initialises the Arraylist of type Button to map to each tower. Disables any extra Tower buttons if player doesn't
     * own that tower.
     */
    public void initializeRenameTowers(){
        initializeDisplay(renameTowerButtons, renameTower1, renameTower2, renameTower3, renameTower4, renameTower5, renameTower6, renameTower7, renameTower8, renameTower9, renameTower10);
        enableAllButtonsRenameTower(renameTowerButtons);
        renameTowersField.setText("");
        mapTowersToButtons(renameTowerButtons, renameTowerMap);
        enableTowerRenameButtons();
    }

    /**
     * Enables all tower buttons in the renameTowerDisplay
     * @param renameTowerButtons        All tower buttons in renameTowerDisplay
     */
    public void enableAllButtonsRenameTower(ArrayList<Button> renameTowerButtons){
        for (Button button: renameTowerButtons){
            button.setDisable(false);
        }
    }

    /**
     * Maps each tower to a button stored in a Map.
     * @param renameTowerButtons        Tower buttons to be mapped.
     * @param towerMap      map that buttons will be mapped to towers in
     */
    public void mapTowersToButtons(ArrayList<Button> renameTowerButtons, Map<Button, Tower> towerMap){
        ArrayList<Tower> towers = playerInfoService.getTowers();
        int buttonIndex = 0;
        for (Tower tower: towers){
            Button button = renameTowerButtons.get(buttonIndex);
            button.setText(tower.getTowerName());
            towerMap.put(button, tower);
            buttonIndex++;
        }
    }



    /**
     * Disables any rename tower buttons that aren't mapped to a player tower. Enables the
     * Buttons that are mapped to a tower.
     */
    private void enableTowerRenameButtons(){
        List<Tower> towers = playerInfoService.getTowers();
        int numTowers = towers.size();
        for (int i = numTowers; i < renameTowerButtons.size(); i++) {
            renameTowerButtons.get(i).setDisable(true);
        }
        for (int i = 0; i < numTowers; i++) {
            renameTowerButtons.get(i).setDisable(false);
        }
    }

    /**
     * Sets the player chosen tower to be renamed to enable. Sets all other buttons to disabled
     */
    @FXML
    public void onRenameTowerButtonClicked(ActionEvent event){
        Button clickedButton = (Button) event.getSource();
        for(Button button: renameTowerButtons){
            if (button == clickedButton){
                button.setDisable(false);
            }
            else{
                button.setDisable(true);
            }
        }
    }


    /**
     * Action when confirmRenameButton is clicked. Renames the tower corresponding to the selected button.
     */
    @FXML
    public void onConfirmRenameClicked(){
        String playerInputRename = renameTowersField.getText();
        boolean towerRenamed = false;
        for (Button button: renameTowerButtons){
            if (!button.isDisable()){
                Tower towerToBeRenamed = renameTowerMap.get(button);
                if (playerInputRename.length() < 8 && !playerInputRename.isEmpty()) {
                    towerToBeRenamed.setName(playerInputRename);
                    inventoryDisplay.setVisible(true);
                    renameTowersDisplay.setVisible(false);
                    towerRenamed = true;
                }
                else if (playerInputRename.length() >= 8) {
                    errorLabelRenameTowerEmpty.setVisible(false);
                    errorLabelRenameTowerTooLong.setVisible(true);
                }
                else {
                    errorLabelRenameTowerTooLong.setVisible(false);
                    errorLabelRenameTowerEmpty.setVisible(true);
                }
            }
        }
        if (towerRenamed) {
            inventoryDisplay.setVisible(true);
            renameTowersDisplay.setVisible(false);
            for (Button b : renameTowerButtons) {
                b.setDisable(false);
            }
            initializeInventory();
            initializeUseUpgrade();
        }

    }

    /**
     * Action when backButton5 is clicked. Makes the renameTowersDisplay invisible and the inventory display visible.
     */
    @FXML
    public void onRenameTowersCloseClicked(){
        renameTowersDisplay.setVisible(false);
        inventoryDisplay.setVisible(true);
        initializeRenameTowers();
    }



    /**
     * Sets up the sell display for use.
     */
    private void initializeSellDisplay(){
        setSalePrices();
        initializeDisplay(sellTowerButtons, sellTower1, sellTower2, sellTower3, sellTower4, sellTower5, sellTower6, sellTower7, sellTower8, sellTower9, sellTower10);
        sellUpgradeButtons.add(sellChangeResourceButton);
        sellUpgradeButtons.add(sellFixTowerButton);
        sellUpgradeButtons.add(sellIncreaseResourceButton);
        sellUpgradeButtons.add(sellLevelIncreaseButton);
        sellUpgradeButtons.add(sellReloadingSpeedIncreaseButton);
        confirmSaleButton.setDisable(true);
        setSellButtonLabels(playerInfoService.getUpgradesCount());
        enableSellTowerButtons();
        enableSellUpgradeButtons(sellUpgradeButtons);
        mapSellUpgrades(sellUpgradeButtons);
        mapSellTowers();
        totalAmountReceivedLabel.setText("0");
    }


    /**
     * Sets the sale prices of each tower as per tower's level
     */
    private void setSalePrices(){
        for(Tower tower: playerInfoService.getTowers()){
            tower.setSalePrice(tower.getLevel());
        }
        mapTowerPriceLabels();
    }


    /**
     * Maps each tower price label in the sellDisplay to a tower
     */
    private void mapTowerPriceLabels() {
        List<Label> labelsToAdd = Arrays.asList(towerPriceLabel1, towerPriceLabel2, towerPriceLabel3, towerPriceLabel4, towerPriceLabel5,
                towerPriceLabel6, towerPriceLabel7, towerPriceLabel8, towerPriceLabel9, towerPriceLabel10);
        int i = 0;
        for (Tower tower : playerInfoService.getTowers()) {
            tower.setSalePrice(tower.getLevel());
            labelsToAdd.get(i).setText("$" + tower.getSalePrice());

            i++;
        }
    }


    /**
     * Enables each sellUpgradeButton. Disables if player doesn't own any of that particular upgrade.
     * @param sellUpgradeButtons        ArrayList of all the sellUpgrade buttons
     */
    private void enableSellUpgradeButtons(ArrayList<Button> sellUpgradeButtons){
        Integer[] upgradesCount = playerInfoService.getUpgradesCount();
        for (int i = 0; i < 5; i++){
            if (upgradesCount[i] == 0){
                sellUpgradeButtons.get(i).setDisable(true);
            }
            else{
                sellUpgradeButtons.get(i).setDisable(false);
            }
        }
    }

    /**
     * Maps sell upgrade buttons into a HashMap with count of said upgrade
     * @param sellUpgradeButtons        ArrayList of all the sellUpgrade buttons
     */

    private void mapSellUpgrades(ArrayList<Button> sellUpgradeButtons){
        Integer[] upgradesCount = playerInfoService.getUpgradesCount();
        int i = 0;
        while (i < 5){
            sellUpgradesMap.put(sellUpgradeButtons.get(i), upgradesCount[i]);
            i++;
        }
    }


    /**
     * Maps each sell tower button to a tower the player owns
     */
    private void mapSellTowers(){
        List<Button> buttonsToAdd = Arrays.asList(sellTower1,sellTower2,sellTower3,sellTower4,sellTower5,sellTower6,
                sellTower7,sellTower8,sellTower9,sellTower10);
        int i = 0;
        for(Tower tower: playerInfoService.getTowers()){
            sellTowerMap.put(buttonsToAdd.get(i), tower);
            i++;
        }
    }


    /**
     * Method for when a sell upgrade button is clicked. Enables all buttons if a button is clicked twice (effectively
     * unselecting that button), disables all other buttons otherwise.
     * @param event     Event when button is clicked
     */

    @FXML
    private void onSellUpgradeButtonClicked(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        boolean buttonClicked = false;
        if (clickedButton == upgradeToBeSold) {

            int currentTotalAmount = Integer.parseInt(totalAmountReceivedLabel.getText());
            currentTotalAmount -= 50;
            totalAmountReceivedLabel.setText(String.valueOf(currentTotalAmount));
            upgradeToBeSold = null;
            for (Button btn : sellUpgradeButtons) {
                btn.setDisable(false);
                if (sellUpgradesMap.get(btn) == 0){
                    btn.setDisable(true);
                }
            }
            confirmSaleButton.setDisable(true);
            return;
        }

        for (Button button : sellUpgradeButtons) {
            if (button == clickedButton) {
                upgradeToBeSold = button;
                button.setDisable(false);
                buttonClicked = true;
            }
            else {
                button.setDisable(true);
            }
        }

        if (buttonClicked) {
            confirmSaleButton.setDisable(false);
        }
        else{
            confirmSaleButton.setDisable(true);
        }


        int currentTotalAmount = Integer.parseInt(totalAmountReceivedLabel.getText());
        currentTotalAmount += 50;
        totalAmountReceivedLabel.setText(String.valueOf(currentTotalAmount));

    }



    /**
     * Method for when a sell upgrade button is clicked. Enables all buttons if a button is clicked twice (effectively
     * unselecting that button), disables all other buttons otherwise.
     * @param event     Event when button is clicked
     */
    @FXML
    private void onSellTowerButtonClicked(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        if (clickedButton == towerToBeSold) {
            int currentTotalAmount = Integer.parseInt(totalAmountReceivedLabel.getText());
            currentTotalAmount -= sellTowerMap.get(clickedButton).getSalePrice();
            totalAmountReceivedLabel.setText(String.valueOf(currentTotalAmount));
            towerToBeSold = null;
            for (Button btn : sellTowerButtons) {
                btn.setDisable(false);
            }
            int i = playerInfoService.getTowers().size();
            while(i < 10){
                sellTowerButtons.get(i).setDisable(true);
                i++;
            }
            confirmSaleButton.setDisable(true);
            return;
        }

        for (Button button : sellTowerButtons) {
            if (button != clickedButton) {
                button.setDisable(true);
            }
        }
        int currentTotalAmount = Integer.parseInt(totalAmountReceivedLabel.getText());
        currentTotalAmount += sellTowerMap.get(clickedButton).getSalePrice();
        totalAmountReceivedLabel.setText(String.valueOf(currentTotalAmount));

        towerToBeSold = clickedButton;
        confirmSaleButton.setDisable(false);
    }


    /**
     * Gets an instance of upgrade from the button clicked.
     * @param clickedButton     button that is clicked
     * @return      Returns the upgrade that corresponds to the button clicked.
     */
    private Upgrade getInstanceOfUpgradeFromButton(Button clickedButton){
        Upgrade upgradeToSell = null;
        ArrayList<Upgrade> playerUpgrades = playerInfoService.getUpgrades();
        if (clickedButton == sellChangeResourceButton){
            for (Upgrade upgrade: playerUpgrades){
                if (upgrade instanceof ChangeResource){
                    upgradeToSell = upgrade;
                    break;
                }
            }
        }
        else if (clickedButton == sellFixTowerButton) {
            for (Upgrade upgrade: playerUpgrades){
                if (upgrade instanceof FixTower){
                    upgradeToSell = upgrade;
                    break;
                }
            }}
        else if (clickedButton == sellIncreaseResourceButton) {
            for (Upgrade upgrade : playerUpgrades) {
                if (upgrade instanceof IncreaseResource) {
                    upgradeToSell = upgrade;
                    break;
                }
            }
        }
        else if (clickedButton == sellLevelIncreaseButton) {
            for (Upgrade upgrade : playerUpgrades) {
                if (upgrade instanceof LevelIncrease) {
                    upgradeToSell = upgrade;
                    break;
                }
            }
        }
        else if (clickedButton == sellReloadingSpeedIncreaseButton) {
            for (Upgrade upgrade: playerUpgrades){
                if (upgrade instanceof ReloadingSpeedIncrease){
                    upgradeToSell = upgrade;
                    break;
                }
            }
        }
        clickedButton.setDisable(true);
    return upgradeToSell;
    }


    /**
     * Method to sell when confirmSaleButton is clicked.
     */
    @FXML
    private void onConfirmSaleClicked(){
        int playerMoney = playerInfoService.getMoney();
        if (towerToBeSold != null){
            towerToBeSold.setText("       ");
            int towerSalePrice = sellTowerMap.get(towerToBeSold).getSalePrice();
            playerInfoService.getTowers().remove(sellTowerMap.get(towerToBeSold));
            ArrayList<Tower> copyMainPlayerTowers = new ArrayList<>(playerInfoService.getMainPlayerTowers());
            for(Tower tower: copyMainPlayerTowers){
                if (tower == towerToBeUpgrade){
                    playerInfoService.getMainPlayerTowers().remove(tower);
                }
            }
            playerMoney += towerSalePrice;
        }
        if (upgradeToBeSold != null){
            if (sellUpgradesMap.get(upgradeToBeSold) == 0){
                upgradeToBeSold.setDisable(true);
            }
            Upgrade upgradeToSell = getInstanceOfUpgradeFromButton(upgradeToBeSold);
            int upgradeSalePrice = 50;
            playerMoney += upgradeSalePrice;
            playerInfoService.getUpgrades().remove(upgradeToSell);
        }
        for (Map.Entry<CheckBox, Tower> entry : towerInventoryMap.entrySet()) {
            CheckBox checkbox = entry.getKey();
            checkbox.setSelected(false);
        }


        playerInfoService.setMoney(playerMoney);
        initializeSellDisplay();
        initialize();

    }

    /**
     * Sets the labels in the sellDisplay
     * @param upgradesCount     Count of all player owned upgrades.
     */
    private void setSellButtonLabels(Integer[] upgradesCount){
        sellChangeResourceButton.setText("Change Resource: " + upgradesCount[0]);
        sellFixTowerButton.setText("Fix Tower: " + upgradesCount[1]);
        sellIncreaseResourceButton.setText("Increase Resource: " + upgradesCount[2]);
        sellLevelIncreaseButton.setText("Level Increase: " + upgradesCount[3]);
        sellReloadingSpeedIncreaseButton.setText("Reloading Speed Increase: " + upgradesCount[4]);
        List<Tower> towers = playerInfoService.getTowers();
        int numTowers = Math.min(sellTowerButtons.size(), towers.size());
        for (int i = 0; i < numTowers; i++) {
            if (towers.get(i).getTowerName() != null) {
                sellTowerButtons.get(i).setText(towers.get(i).getTowerName());
            }
        }
        int j = playerInfoService.getTowers().size();
        while (j < 10){
            sellTowerButtons.get(j).setText("       ");
            j++;
        }

    }


    /**
     * Enables all buttons corresponding to the player owned towers. Disables any buttons the player doesn't own.
     */
    private void enableSellTowerButtons(){
        disableButtons(sellTowerButtons);
    }


    /**
     * Method for when the back button is clicked in sellDisplay
     */
    @FXML
    private void onSellBackButtonClicked(){
        sellDisplay.setVisible(false);
        inventoryDisplay.setVisible(true);
        initializeInventory();
    }

    /**
     * Method for when the checkStatsButton is clicked. Sets inventoryDisplay to invisible,
     * checkStatsDisplay to visible
     */
    @FXML
    private void onCheckStatsClicked(){
        inventoryDisplay.setVisible(false);
        checkStatsDisplay.setVisible(true);
        initializeCheckStats();
    }

    /**
     * Initializes the checkStatsDisplay
     */
    private void initializeCheckStats(){
        initializeDisplay(checkStatsButtons, checkStats1, checkStats2, checkStats3, checkStats4, checkStats5, checkStats6, checkStats7, checkStats8, checkStats9, checkStats10);
        enableAllButtonsCheckStats(checkStatsButtons);
        mapTowersToButtons(checkStatsButtons, checkStatsMap);
        disableExtraCheckStatsButtons();
    }

    /**
     * Method that adds buttons to a list
     * @param displayButtonList Arraylist of buttons
     * @param displayButton1 Button to be added
     * @param displayButton2 Button to be added
     * @param displayButton3 Button to be added
     * @param displayButton4 Button to be added
     * @param displayButton5 Button to be added
     * @param displayButton6 Button to be added
     * @param displayButton7 Button to be added
     * @param displayButton8 Button to be added
     * @param displayButton9 Button to be added
     * @param displayButton10 Button to be added
     */
    private void initializeDisplay(ArrayList<Button> displayButtonList, Button displayButton1, Button displayButton2, Button displayButton3, Button displayButton4, Button displayButton5,
                                   Button displayButton6, Button displayButton7, Button displayButton8, Button displayButton9, Button displayButton10) {
        displayButtonList.add(displayButton1);
        displayButtonList.add(displayButton2);
        displayButtonList.add(displayButton3);
        displayButtonList.add(displayButton4);
        displayButtonList.add(displayButton5);
        displayButtonList.add(displayButton6);
        displayButtonList.add(displayButton7);
        displayButtonList.add(displayButton8);
        displayButtonList.add(displayButton9);
        displayButtonList.add(displayButton10);
    }

    /**
     * enables all buttons in checkStatsDisplay
     * @param checkStatsButtons     All buttons in checkStatsDisplay
     */
    public void enableAllButtonsCheckStats(ArrayList<Button> checkStatsButtons){
        for (Button button: checkStatsButtons){
            button.setDisable(false);
        }
    }


    /**
     * Method that sets labels for when a button in checkStatsDisplay is pressed.
     * @param event     Event that occurs when button is pressed.
     */
    @FXML
    public void onCheckStatsButtonClicked(ActionEvent event){
        Button clickedButton = (Button) event.getSource();
        for(Button button: checkStatsButtons){
            if (button == clickedButton){
                towerNameLabel.setText("Tower Name: " + checkStatsMap.get(button).getTowerName());
                towerResourceLabel.setText("Tower Resource: " + checkStatsMap.get(button).getResourceType());
                towerReloadingSpeedLabel.setText("Tower Reloading Speed: " + checkStatsMap.get(button).getReloadingSpeed());
                towerResourceAmountLabel.setText("Tower Resource Amount: " + checkStatsMap.get(button).getResourceAmount());
                towerLevelLabel.setText("Tower Level: " + checkStatsMap.get(button).getLevel());
                if (checkStatsMap.get(button).getIsTowerBroken()) {
                    towerStatusLabel.setText("Tower Status: Broken");
                }
                else {
                    towerStatusLabel.setText("Tower Status: Working");
                }

            }
        }
    }


    /**
     * Disables any buttons that aren't mapped to a tower in checkStatsDisplay.
     */
    private void disableExtraCheckStatsButtons(){
        disableButtons(checkStatsButtons);
    }

    /**
     * <ethod that disables buttons
     * @param checkStatsButtons Arraylist of buttons to be disabled
     */

    private void disableButtons(ArrayList<Button> checkStatsButtons) {
        int numTowers = playerInfoService.getTowers().size();
        while (numTowers < checkStatsButtons.size()){
            checkStatsButtons.get(numTowers).setDisable(true);
            numTowers++;
        }
        numTowers = playerInfoService.getTowers().size();
        for (int i = 0; i < numTowers; i++){
            checkStatsButtons.get(i).setDisable(false);
        }
    }

    /**
     * Method when checkStatsBackButton is clicked. Sets checkStats to invisible, inventory to visible.
     */
    @FXML
    private void onCheckStatsBackButtonClicked(){
        checkStatsDisplay.setVisible(false);
        inventoryDisplay.setVisible(true);
    }


    /**
     * Action when the startGameButton is clicked. Closes round and launches gameplay
     */
    public void onStartGameClicked()  {
        gameManager.closeBeforeRound();
    }

}
