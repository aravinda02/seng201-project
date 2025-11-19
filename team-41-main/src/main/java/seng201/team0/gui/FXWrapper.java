package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import seng201.team0.services.GameManager;

import java.io.IOException;

/**
 * Class that initializes the JavaFX stage and holds the logic for opening each fxml file in the app
 */
public class FXWrapper {
    /** Pane that the app is held in*/
    @FXML
    private BorderPane borderPane;
    /** Primary stage */

    private Stage stage;

    /**
     * Initializes the FXWrapper with the primary stage.
     * @param stage The primary stage of the application
     */
    public void init(Stage stage) {
        this.stage = stage;
        new GameManager(
                this::launchMain,
                this::launchGameplay,
                this::launchBeforeRound,
                this::launchTowerSelection,
                this::launchTowerNames,
                this::launchEndScreen,
                this::clearPane);
    }
    /**
     * Launches the main screen of the application.
     * @param gameManager The game manager handling the game state
     */

    public void launchMain(GameManager gameManager) {
        try {
            FXMLLoader setupLoader = new FXMLLoader(getClass().getResource("/fxml/setup_screen.fxml"));
            // provide a custom Controller with parameters
            setupLoader.setControllerFactory(param -> new SetupScreenController(gameManager));
            Parent setupParent  = setupLoader.load();
            borderPane.setCenter(setupParent);
            stage.setTitle("Setup Screen");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Clears all children from the pane.
     */
    public void clearPane() {
        borderPane.getChildren().removeAll(borderPane.getChildren());
    }
    /**
     * Launches the tower selection screen.
     * @param gameManager The game manager handling the game state
     */
    public void launchTowerSelection(GameManager gameManager) {
        try {
            FXMLLoader mainScreenLoader = new FXMLLoader(getClass().getResource("/fxml/tower_selection.fxml"));
            mainScreenLoader.setControllerFactory(param -> new TowerSelectionController(gameManager));
            Parent setupParent  = mainScreenLoader.load();
            borderPane.setCenter(setupParent);
            stage.setTitle("Tower Selection");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Launches the before round screen.
     * @param gameManager The game manager handling the game state
     */
    public void launchBeforeRound(GameManager gameManager) {
        try {
            FXMLLoader mainScreenLoader = new FXMLLoader(getClass().getResource("/fxml/before_round.fxml"));
            mainScreenLoader.setControllerFactory(param -> new BeforeRoundController(gameManager));
            Parent setupParent  = mainScreenLoader.load();
            borderPane.setCenter(setupParent);
            stage.setTitle("Pre Round Setup");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Launches the gameplay screen.
     * @param gameManager The game manager handling the game state
     */
    public void launchGameplay(GameManager gameManager) {
        try {
            FXMLLoader mainScreenLoader = new FXMLLoader(getClass().getResource("/fxml/gameplay.fxml"));
            mainScreenLoader.setControllerFactory(param -> new GameplayController(gameManager));
            Parent setupParent  = mainScreenLoader.load();
            borderPane.setCenter(setupParent);
            stage.setTitle("Gameplay");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Launches the tower name selection screen.
     * @param gameManager The game manager handling the game state
     */
    public void launchTowerNames(GameManager gameManager) {
        try {
            FXMLLoader mainScreenLoader = new FXMLLoader(getClass().getResource("/fxml/tower_name_selection.fxml"));
            mainScreenLoader.setControllerFactory(param -> new TowerNamesController(gameManager));
            Parent setupParent  = mainScreenLoader.load();
            borderPane
                    .setCenter(setupParent);
            stage.setTitle("Tower Name Selection");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Launches the end screen.
     * @param gameManager The game manager handling the game state
     */
    public void launchEndScreen(GameManager gameManager) {
        try {
            FXMLLoader mainScreenLoader = new FXMLLoader(getClass().getResource("/fxml/end_screen.fxml"));
            mainScreenLoader.setControllerFactory(param -> new EndScreenController(gameManager));
            Parent setupParent  = mainScreenLoader.load();
            borderPane.setCenter(setupParent);
            stage.setTitle("End Screen");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
