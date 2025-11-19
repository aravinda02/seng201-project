package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.services.GameManager;
import seng201.team0.services.PlayerInfoService;

/**
 * EndScreenController class manages the end screen of the game.
 */
public class EndScreenController {
    /**
     * Labels in the scene
     */
    @FXML
    Label successMessageLabel, moneyEarnedLabel, scoreLabel, roundsAttemptedLabel, roundsCompletedLabel;
    /** Button in scene that handles playing again */
    @FXML
    Button playAgainButton;
    /** Button in scene that handles closing the game */
    @FXML
    Button closeGameButton;
    /** Game Manager instance*/
    private final GameManager gameManager;
    /** PlayerInfoService instance */
    private final PlayerInfoService playerInfoService;
    /**
     * Constructor for the EndScreenController class.
     * @param gameManager The game manager handling the game state
     */
    public EndScreenController(GameManager gameManager){
        this.playerInfoService = PlayerInfoService.getInstance();
        this.gameManager = gameManager;
    }
    /**
     * Initializes the end screen with the player's game information
     */
    @FXML
    public void initialize(){
        if (gameManager.getHasWon()){
            successMessageLabel.setText("Congrats " + playerInfoService.getName() + "!");
            roundsCompletedLabel.setText("You completed them all!");
        }
        else{
            successMessageLabel.setText("You lost " + playerInfoService.getName());
            roundsCompletedLabel.setText("You completed " + (gameManager.getCurrentRound() -1) + " rounds");
        }
        moneyEarnedLabel.setText("Money Earned: $" + playerInfoService.getTotalMoneyEarned());
        scoreLabel.setText("Score: " + calculateScore());

        roundsAttemptedLabel.setText("You attempted " + playerInfoService.getRounds() + " rounds");
    }
    /**
     * Activated when the play again button is clicked
     * Resets the game
     */
    @FXML
    public void onPlayAgainButtonClicked(){
        gameManager.closeScreenPlayAgain();
    }
    /**
     * Handles the action when the close game button is clicked.
     * Closes the game application.
     */
    @FXML
    public void onCloseGameButtonClicked() {
        gameManager.closeGame();
    }

    /**
     * Calculates the player's score based on money and round /// don't forget to change this if calculation changes
     * @return The calculated score as a String
     */
    private String calculateScore() {
        int score = playerInfoService.getTotalMoneyEarned() + (gameManager.getCurrentRound() * 100); // some score calculation
        return String.valueOf(score);
    }
}
