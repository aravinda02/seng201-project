package seng201.team0.gui;

import javafx.beans.binding.IntegerBinding;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import seng201.team0.services.GameManager;
import seng201.team0.models.items.towers.*;
import seng201.team0.services.PlayerInfoService;
import javafx.beans.binding.Bindings;

import java.util.HashMap;
import java.util.Map;


/**
 * Controller for the tower_selection.fxml window
 */
public class TowerSelectionController extends BaseController {

    /** Check box to pick the Food Tower */
    @FXML
    private CheckBox towerCheckBox1, towerCheckBox2, towerCheckBox3, towerCheckBox4, towerCheckBox5;

    /** Button to confirm tower selection */
    @FXML
    private Button confirmTowerSelection;


    /** Hash map to map each check box to each tower */
    private final Map<CheckBox, Tower> towerSelectionMap = new HashMap<>();

    /** Service class playerInfoService to store and access player data */
    private PlayerInfoService playerInfoService;

    /** Sets the current number of checkboxes selected to the user selected amount */
    private final IntegerBinding numCheckBoxesSelected;

    /** Sets the value of the max number of checkboxes selected to 3 */
    private final int maxNumberSelected = 3;
    /** Group of selected and unselected checkboxes for tower selection */
    private final CheckBoxGroup group;
    /** Instance of Game Manager */
    private final GameManager gameManager;

    /**
     * Constructor that creates a group of selected and unselected sets of checkboxes for the
     * checkboxes to be sorted into.
     * Creates the binding on the number of selected checkboxes
     */
    public TowerSelectionController (GameManager gameManager){
        this.gameManager = gameManager;
        group = createCheckBoxGroup();
        numCheckBoxesSelected = Bindings.size(group.selectedCheckBoxes);
    }

    /**
     * Initialise the tower selection  window.
     * Sets up checkboxes for tower selection and initialises player info service
     */
    @FXML
    public void initialize() {
        playerInfoService = PlayerInfoService.getInstance();
        configureMap();

        confirmTowerSelection.setDisable(true);

        numCheckBoxesSelected.addListener((obs, oldSelectedCount, newSelectedCount) -> {
            if (newSelectedCount.intValue() >= maxNumberSelected) {
                group.unselectedCheckBoxes.forEach(cb -> cb.setDisable(true));
                confirmTowerSelection.setDisable(false);
            } else {
                group.unselectedCheckBoxes.forEach(cb -> cb.setDisable(false));
                confirmTowerSelection.setDisable(true);
            }
        });
        confirmTowerSelection.setOnAction(this::onTowersSelectedConfirmed);
        configureAllCheckBoxes(towerSelectionMap, group);
    }



    /**
     * Adds a tower to the player's inventory
     * @param tower         Tower object to be added to players inventory
     */
    public void addTower(Tower tower) {
        playerInfoService.addTower(tower);
    }

    /**
     * FXML function for when tower selection is confirmed
     * Iterates through selected checkboxes and adds them to the player's inventory
     * Transitions UI to next screen
     */
    @FXML
    public void onTowersSelectedConfirmed(ActionEvent e){
        playerInfoService.cleanPlayerTowers();
        group.selectedCheckBoxes.forEach(checkBox -> {
            Tower tower = towerSelectionMap.get(checkBox);
            if (tower != null) {
                addTower(tower);
            }
        });
        gameManager.closeTowerSelection();


    }

    /**
     * Configures the mapping of checkboxes to towers
     */
    public void configureMap() {
        towerSelectionMap.put(towerCheckBox1, new FoodTower());
        towerSelectionMap.put(towerCheckBox2, new SteelTower());
        towerSelectionMap.put(towerCheckBox3, new WaterTower());
        towerSelectionMap.put(towerCheckBox4, new WoodTower());
        towerSelectionMap.put(towerCheckBox5, new CoalTower());
    }

}
