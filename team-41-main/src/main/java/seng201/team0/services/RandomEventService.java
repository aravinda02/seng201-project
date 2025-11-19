package seng201.team0.services;
import seng201.team0.models.items.Upgrades.*;
import seng201.team0.models.items.towers.Tower;

import java.util.Random;

/**
 * Random event service class for random events that occur to towers
 */
public class RandomEventService {
    /** Probability of a random break occuring */
    private double chanceOfBreaking = 0.1;

    /** Probability of random increase to stats occuring */
    private double chanceOfIncreaseStats = 0.1;

    /**
     * Constructor
     * @param tower     chanceOfBreaking based off tower's chanceOfBreaking
     */
    public RandomEventService(Tower tower){
        this.chanceOfBreaking = tower.getChanceOfBreaking();
    }

    /**
     * Method that determines if a tower will break
     * @return      Boolean value for whether it will break
     */

    public boolean doesTowerBreak(){
        boolean doesBreak = Math.random() < chanceOfBreaking;
        return doesBreak;
    }

    /**
     * Method that determines if stats will increase
     * @return       Boolean value for whether stats will increase
     */
    public boolean doesIncreaseOccur(){
        boolean increaseOccurs = Math.random() < chanceOfIncreaseStats;
        return increaseOccurs;
    }

    /**
     * Method to randomly get an upgrade to apply to a tower
     * @return      Returns the upgrade to apply
     */
    public Upgrade getRandomUpgrade() {
        Upgrade increaseResource = new IncreaseResource(10, 0),
                levelIncrease = new LevelIncrease(0), fixTower = new FixTower(0),
                reloadingSpeedIncrease = new ReloadingSpeedIncrease(0.1F, 0);
        Random rng = new Random();
        int upgradePicker = rng.nextInt(6);
        if (upgradePicker == 1) {
            return increaseResource;
        } else if (upgradePicker == 2) {
            return levelIncrease;
        } else if (upgradePicker == 3) {
            return fixTower;
        } else if (upgradePicker == 4) {
            return reloadingSpeedIncrease;
        }
        return null;
    }


}
