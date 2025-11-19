package seng201.team0.gui;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.AnchorPane;
import seng201.team0.models.Cart;
import seng201.team0.services.GameManager;
import seng201.team0.models.items.towers.Tower;
import seng201.team0.services.PlayerInfoService;
import seng201.team0.services.RoundService;

import java.util.List;

/**
 * Controller class for main gameplay screen
 */
public class GameplayController {
    /** List view of carts in the game */
    @FXML
    private ListView<Cart> cartListView;
    /** List view of towers in the game */

    @FXML
    private ListView<Tower> towerListView;
    /** Anchor pane that contains tower information or cart information */
    @FXML
    private AnchorPane popupAnchorPane;
    /** Labels in the scene */
    @FXML
    private Label moneyDisplay, nameAndLevelLabel, resourceLabel, reloadAmountLabel, reloadSpeedLabel;
    /** Instance of round service*/
    private final RoundService roundService;
    /** Instance of Game Manager*/
    private final GameManager gameManager;
    /** Instance of player info service*/
    private final PlayerInfoService playerInfoService;
    /**
     * Static instance method so that
     */
    private static GameplayController instance;


    /**
     * Constructor to get instances of singleton service classes and set game manager
     */
    public GameplayController(GameManager gameManager) {
        this.gameManager = gameManager;
        roundService = RoundService.getInstance();
        playerInfoService = PlayerInfoService.getInstance();
        instance = this;
    }

    /**
     * Static method to get an instance of the controller
     * @return  Instance of the controller
     */
    public static GameplayController getInstance() {
        return instance;
    }

    /**
     * Initialize method for the listviews, repurposed from tutorial 2 extension,
     * the money display, text is bound to the players money value
     */
    public void initialize() {
        playerInfoService.ensureActiveTowers();
        initializeCartView();
        initializeTowerView();
        initializeMoneyDisplay();
    }

    /**
     * Method to initialize the cart list view
     * Gets carts from the current round and creates each of their cells
     * On clicking the carts, displays its details
     */
    public void initializeCartView(){
        List<Cart> carts = roundService.getCartsForRound(gameManager.getCurrentRound());
        cartListView.setCellFactory(new CartCellFactory());
        cartListView.setItems(gameManager.getObservableCarts());
        gameManager.initializeCarts(carts);

        cartListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        cartListView.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Cart>) change -> {
            popupAnchorPane.setVisible(true);
            if (!change.getList().isEmpty()) {
                Cart selectedCart = cartListView.getSelectionModel().getSelectedItem();
                if (selectedCart != null) {
                    updateCartDetails(selectedCart);
                }
            }
        });
    }

    /**
     * Method to initialize towers in their list view
     * Gets towers from the players main set of towers and displays them in the list view
     * On clicking a tower, displays its info
     */
    public void initializeTowerView(){
        towerListView.setCellFactory(new TowerCellFactory());
        towerListView.setItems(FXCollections.observableArrayList(playerInfoService.getMainPlayerTowers()));
        towerListView.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Tower>) change -> {
            popupAnchorPane.setVisible(true);
            if (!change.getList().isEmpty()) {
                Tower selectedTower = towerListView.getSelectionModel().getSelectedItem();
                if (selectedTower != null) {
                    updateTowerDetails(selectedTower);
                }
            }
        });
    }

    /**
     * Binds the money label to the player's money count, formatted
     */
    public void initializeMoneyDisplay(){
        StringBinding formattedMoneyBinding = Bindings.createStringBinding(
                () -> String.format("Money: $%d", playerInfoService.getPlayerInfo().moneyProperty().get()),
                playerInfoService.getPlayerInfo().moneyProperty()
        );

        moneyDisplay.textProperty().bind(formattedMoneyBinding);
    }



    /**
     * Method to update the tower details when it's clicked in list view
     * Displays tower name, level, resource type, amount reloaded per unload, and reload speed
     * @param tower The tower that is having its info displayed
     */
    private void updateTowerDetails(Tower tower) {
        nameAndLevelLabel.setText(tower.getTowerName() + " - Level: " + tower.getLevel());
        resourceLabel.setText("Resources: " + tower.getResourceType());
        reloadAmountLabel.setText("Reload Amount: " + tower.getResourceAmount());
        reloadSpeedLabel.setText("Reload Speed: " + tower.getReloadingSpeed() + " sec");
    }

    /**
     * Method to update the cart details when it's clicked in list view
     * Displays cart resource type, speed and current fill amount compared to max. Doesn't have a reload speed
     * @param cart  The cart that is having its info displayed
     */
    private void updateCartDetails(Cart cart) {
        nameAndLevelLabel.setText(cart.getResourceType() + " Cart");
        resourceLabel.setText("Speed: " + cart.getSpeed());
        reloadAmountLabel.setText("Filled: " + cart.getCurrentFill()+ "/" + cart.getSize());
        reloadSpeedLabel.setText("");
    }



}
