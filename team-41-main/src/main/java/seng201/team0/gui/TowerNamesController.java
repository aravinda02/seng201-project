package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.services.GameManager;
import seng201.team0.models.items.towers.Tower;
import seng201.team0.services.PlayerInfoService;
import javafx.scene.control.TextField;

import java.util.ArrayList;


/**
 * Controller for the tower_name_selection.fxml scene
 */

public class TowerNamesController {

    /** Text field for to name the first tower */

    @FXML
    private TextField textField1;

    /** Text field for to name the second tower */
    @FXML
    private TextField textField2;

    /** Text field for to name the third tower */
    @FXML
    private TextField textField3;

    /** Shows the default name of the first tower */
    @FXML
    private Label textArea1;

    /** Shows the default name of the second tower */
    @FXML
    private Label textArea2;

    /** Shows the default name of the third tower */
    @FXML
    private Label textArea3;

    /**
     * Error label to be shown when name is invalid
     */
    @FXML
    private Label errorLabel;



    /** Service class playerInfoService to store and access player data */
    private PlayerInfoService playerInfoService;
    /** Instance of Game Manager*/
    private final GameManager gameManager;

    /**
     * Constructor for TowerNamesController
     * @param gameManager       Game Manager for switching screens
     */
    public TowerNamesController(GameManager gameManager) {
        this.gameManager = gameManager;
    }


    /**
     * initializes the TowerNames window
     * Sets up text boxes and confirm selection button
     */
    @FXML
    public void initialize() {
        playerInfoService = PlayerInfoService.getInstance();
        changeTextArea();
    }

    /**
     * Changes the text area of the fields to the towers that
     * user picked
     */
    public void changeTextArea() {
        ArrayList<String> textNames = new ArrayList<>();
        for (Tower tower : playerInfoService.getTowers()) {
            textNames.add(tower.getTowerName());
        }
        textArea1.setText(textNames.get(0));
        textArea2.setText(textNames.get(1));
        textArea3.setText(textNames.get(2));
    }


    /**
     * Sets the names of the towers and prints the towers names out after
     */
    public void onTowerNamesConfirmed() {
        ArrayList<String> names = new ArrayList<>();
        names.add(textField1.getText());
        names.add(textField2.getText());
        names.add(textField3.getText());
        boolean validName = true;
        for (String name: names){
            if(name.strip().length() > 7){
                errorLabel.setVisible(true);
                validName = false;
                break;
            }
            else{
                errorLabel.setVisible(false);
            }
        }
        if(validName) {
            int i = 0;
            while (i < playerInfoService.getTowers().size()) {
                Tower tempTower = playerInfoService.getTowers().get(i);
                String tempName = names.get(i);
                if (names.get(i).strip().isEmpty()) {
                    tempName = tempTower.getTowerName();
                }
                tempTower.setName(tempName);
                playerInfoService.getTowers().set(i, tempTower);
                i++;
            }
            gameManager.closeTowerNameSelection();
        }

    }


}
