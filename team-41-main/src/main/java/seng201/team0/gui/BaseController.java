package seng201.team0.gui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableSet;
import javafx.scene.control.CheckBox;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Base class for controllers so that common code can be used across them
 */
public class BaseController {

    /** List of check box groups */
    List<CheckBoxGroup> checkBoxGroups = new ArrayList<>();

    /**
     * Class that holds checkboxes, so that its easy-to-use separate sets of selected and unselected checkboxes
     * for everything that needs them.
     */
    protected class CheckBoxGroup {
        /**
         * Observable set for selected check boxes
         */
        protected ObservableSet<CheckBox> selectedCheckBoxes = FXCollections.observableSet();
        /**
         * Observable set for unselected check boxes
         */
        protected ObservableSet<CheckBox> unselectedCheckBoxes = FXCollections.observableSet();
    }

    /**
     * Sets up a listener to keep track of selected and unselected checkboxes
     * https://stackoverflow.com/questions/30543460/multiple-but-limited-checkboxes-in-fxml-javafx
     * @param checkBox          Checkbox to be acted on
     * @param group             Unique selected checkbox and unselected checkbox group for its specific use
     */
    protected void configureCheckBox(CheckBox checkBox, CheckBoxGroup group){
        if (checkBox.isSelected()) {
            group.selectedCheckBoxes.add(checkBox);
        } else {
            group.unselectedCheckBoxes.add(checkBox);
        }
        checkBox.selectedProperty().addListener((obs, wasSelected, isNowSelected) -> {
            if (isNowSelected){
                group.unselectedCheckBoxes.remove(checkBox);
                group.selectedCheckBoxes.add(checkBox);
            } else {
                group.selectedCheckBoxes.remove(checkBox);
                group.unselectedCheckBoxes.add(checkBox);
            }
        });
    }

    /**
     * Method to configure all checkboxes in their map
     * @param map       The map the checkboxes are held in
     * @param group     The group of selected and unselected checkboxes they will be a part of
     */
    protected void configureAllCheckBoxes(Map map, CheckBoxGroup group) {
        for (var purchaseOption : map.keySet()) {
            configureCheckBox((CheckBox) purchaseOption, group);
        }
    }

    /**
     * Method to reset checkboxes state of being checked
     * @param map       The map the checkboxes being checked are in.
     */
    protected void turnOffAllCheckBoxesInMap(Map<CheckBox, ?> map) {
        for (CheckBox checkBox : map.keySet()) {
            checkBox.setSelected(false);
        }
    }

    /**
     * Method to create a new group of selected and unselected checkboxes.
     * @return group of selected and unselected checkboxes to be filled
     */
    protected CheckBoxGroup createCheckBoxGroup() {
        CheckBoxGroup group = new CheckBoxGroup();
        checkBoxGroups.add(group);
        return group;
    }
}
