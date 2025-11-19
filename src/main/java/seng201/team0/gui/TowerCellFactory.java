package seng201.team0.gui;

import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Callback;
import seng201.team0.models.items.towers.Tower;

/**
 * Factory class for creating list cells for each tower the player has.
 * Each tower displays the tower's name, level, and a progress bar representation of its reload cool down
 */
public class TowerCellFactory implements Callback<ListView<Tower>, ListCell<Tower>> {
    /**
     * List cell creator
     * @param param     The list view of which to make the list cells for
     * @return          The list cell that is made
     */
    @Override
    public ListCell<Tower> call(ListView<Tower> param) {
        return new ListCell<>() {
            private final HBox hBox = new HBox(3);
            private final VBox vBox = new VBox(3);
            private final Label resourceLabel = new Label();

            private final Label levelLabel = new Label();
            private final ProgressBar reloadProgressBar = new ProgressBar(0);

            {
                resourceLabel.setFont(new Font(15));
                levelLabel.setFont(new Font(12));
                vBox.getChildren().addAll(resourceLabel, levelLabel,
                        new Label("Cooldown"),
                        reloadProgressBar);
                hBox.getChildren().add(vBox);
                reloadProgressBar.setPrefWidth(100);
                reloadProgressBar.setPrefHeight(15);
            }

            @Override
            public void updateItem(Tower tower, boolean empty) {
                super.updateItem(tower, empty);
                if (empty || tower == null) {
                    setGraphic(null);
                } else {
                    resourceLabel.setText(tower.getTowerName());
                    levelLabel.setText("Level: " + tower.getLevel());
                    reloadProgressBar.progressProperty().bind(tower.reloadProgressProperty());
                    setGraphic(hBox);
                }
            }
        };
    }
}
