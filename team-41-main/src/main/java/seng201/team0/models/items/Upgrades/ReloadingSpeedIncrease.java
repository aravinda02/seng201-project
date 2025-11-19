package seng201.team0.models.items.Upgrades;

/**
 * Class to set up an Upgrade of type ReloadingSpeedIncrease
 */
public class ReloadingSpeedIncrease extends Upgrade {

    /** Value of how much tower's reloading speed will increase by */
    private final float reloadingSpeedIncreasePercent;


    /**
     * Constructor
     * @param reloadingSpeedIncrease        The value of reloadingSpeedIncrease to set to
     * @param price     Price of the upgrade
     */
    public ReloadingSpeedIncrease(float reloadingSpeedIncrease, int price) {
        this.reloadingSpeedIncreasePercent = reloadingSpeedIncrease;
        this.price = price;
    }

    /**
     * Getter to return reloadingSpeedIncreaseAmount
     * @return      returns reloadingSpeedIncreasePercent
     */
    public float getReloadingSpeedIncreaseAmount(){return this.reloadingSpeedIncreasePercent;}



}
