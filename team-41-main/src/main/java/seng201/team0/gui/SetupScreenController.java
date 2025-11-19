package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;
import seng201.team0.services.GameManager;
import seng201.team0.services.PlayerInfoService;


/**
 * Controller for the setup_screen.fxml window
 * @author seng201 teaching team
 */
public class SetupScreenController {
    /** Text area where the player enters their name*/
    @FXML
    private TextArea nameTextArea;
    /** Difficulty buttons*/
    @FXML
    private Button easyButton, hardButton;
    /** Error label and label displaying how many rounds are being chosen */
    @FXML
    private Label errorLabel, roundsLabel;
    /** Slider to decide how many rounds to play */
    @FXML
    private Slider roundsSlider;
    /** Service class playerInfoService to store and access player data */
    private PlayerInfoService playerInfoService;
    /** Instance of Game Manager*/
    private final GameManager gameManager;


    /**
     * Constructor
     * @param gameManager The game manager handling the game state
     */
    public SetupScreenController(GameManager gameManager){
        this.gameManager = gameManager;
    }
    /**
     * Initialize the window
     */
    @FXML
    public void initialize() {
        playerInfoService = PlayerInfoService.getInstance();
        roundsSlider.valueProperty().addListener((obs, oldVal, newVal) ->
                roundsSlider.setValue(Math.round(newVal.doubleValue())));
        easyButton.setDisable(true);
        if(playerInfoService.getName() != null){
            nameTextArea.setText(playerInfoService.getName());
        }
    }



    /**
     * FXML method to call when name is confirmed
     */
    @FXML
    public void onConfirmClicked() {
        errorLabel.setText("");
        try {
            String name = nameTextArea.getText();
            playerInfoService.setName(name);
            playerInfoService.setRounds(getSliderValue());

            gameManager.closeMainScreen();
        }
        catch (IllegalArgumentException e) {
            showMessage(e.getMessage());
        }
    }

    /**
     * Displays the number of rounds selected as the slider is moved
     */
    @FXML
    public void onSliderMoved() {
        showNumberRounds();
    }

    /**
     * Gets the value the slider is on
     * @return Slider value
     */
    public int getSliderValue() {
        return (int) roundsSlider.getValue();
    }

    /**
     * Sets the text of label to current slider value
     */
    public void showNumberRounds() {
        int currentCount = getSliderValue();
        roundsLabel.setText(String.valueOf(currentCount));
    }

    /**
     * Shows error message after failed name check
     * @param message message to be displayed
     */
    private void showMessage(String message){
        errorLabel.setText(message);
    }

    /**
     * Handles the clicking of the easy difficulty button, sets the difficulty to hard
     * Disables button on click
     */
    public void onEasyClicked(){
        playerInfoService.setDifficulty("Easy");

        disableButton(easyButton);
        enableButton(hardButton);
    }

    /**
     * Handles the clicking of the hard difficulty button, sets the difficulty to hard
     * Disables button on click
     */
    public void onHardClicked(){
        playerInfoService.setDifficulty("Hard");

        disableButton(hardButton);
        enableButton(easyButton);
    }

    /**
     * Disables button
     * @param button button to be disabled
     */
    public void disableButton(Button button){
        button.setDisable(true);
    }

    /**
     * Enables button
     * @param button button to be enabled
     */
    public void enableButton(Button button){
        button.setDisable(false);
    }



}

