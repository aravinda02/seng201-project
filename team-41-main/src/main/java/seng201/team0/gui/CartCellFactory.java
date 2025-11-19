package seng201.team0.gui;

import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Callback;
import seng201.team0.models.Cart;
/**
 * Factory class for creating list cells for each cart in a round.
 * Each cart displays the cart's resource type, and progress bar representations of its progress along the track,
 * and it's amount filled.
 */
public class CartCellFactory implements Callback<ListView<Cart>, ListCell<Cart>> {
    /**
     * List cell creator
     * @param param Listview of which to make the list cell for
     * @return      List cell that is created
     */
    @Override
    public ListCell<Cart> call(ListView<Cart> param) {
        return new ListCell<>() {
            private final HBox hBox = new HBox(5);
            private final VBox vBox = new VBox(5);
            private final Label resourceLabel = new Label();
            private final ProgressBar trackProgressProgressBar = new ProgressBar(0);
            private final ProgressBar fillLevelProgressBar = new ProgressBar(0);

            {
                resourceLabel.setFont(new Font(15));

                trackProgressProgressBar.setPrefWidth(200);
                trackProgressProgressBar.setPrefHeight(15);
                fillLevelProgressBar.setPrefWidth(200);
                fillLevelProgressBar.setPrefHeight(15);

                vBox.getChildren().addAll(resourceLabel, new Label("Track Progress:"), trackProgressProgressBar, new Label("Cart Fill Level:"), fillLevelProgressBar);
                hBox.getChildren().add(vBox);
            }

            @Override
            public void updateItem(Cart cart, boolean empty) {
                super.updateItem(cart, empty);
                if (empty || cart == null) {
                    setGraphic(null);
                } else {
                    resourceLabel.setText(cart.getResourceType());

                    trackProgressProgressBar.progressProperty().bind(cart.trackProgressProperty());
                    fillLevelProgressBar.progressProperty().bind(cart.fillLevelProperty());

                    setGraphic(hBox);
                }
            }
        };
    }
}
