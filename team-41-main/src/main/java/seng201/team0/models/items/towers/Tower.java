package seng201.team0.models.items.towers;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import seng201.team0.models.Cart;
import seng201.team0.models.items.Item;
import seng201.team0.models.items.Upgrades.*;

public class Tower extends Item {

    /** The amount of the resource the Tower produces */
    protected int resourceAmount;

    /** How quick a tower can do another action */
    protected float reloadingSpeed;
    /** double storing time since last action */
    private double lastActionTime = 0;

    /** The level of the tower */
    protected IntegerProperty level = new SimpleIntegerProperty(0);

    /** The type of resource the tower carries */
    protected String resourceType;

    /** The name of the tower */
    protected String towerName;

    /** The experience points of the tower */
    protected int xp = 0;

    /** The chance of a tower breaking. Will be 0 to start with, and increase as tower gets used */
    protected double chanceOfBreaking = 0.0;

    /**
     * boolean for whether a tower is broken or not
     */
    protected boolean isTowerBroken = false;

    /**
     * The sale price of a tower
     */
    protected IntegerProperty salePrice = new SimpleIntegerProperty();

    /** Double property that represents the progress of the towers reloading */
    private final DoubleProperty reloadProgress = new SimpleDoubleProperty(0);

    /**
     * Constructor for the Tower class
     * @param resourceAmount Amount of resource able to be loaded onto carts per action
     * @param reloadingSpeed Amount of time it takes to load actions
     * @param level          Level of the towers
     */
    public Tower(int resourceAmount, float reloadingSpeed, int level, String resourceType){
        this.resourceAmount = resourceAmount;
        this.reloadingSpeed = reloadingSpeed;
        this.level.set(level);
        this.resourceType = resourceType;
        this.towerName = resourceType;
        this.setSalePrice(level);
        this.level.addListener((observable, oldValue, newValue) -> {
            if (newValue.intValue() > oldValue.intValue()) {
                int levelsGained = newValue.intValue() - oldValue.intValue();
                increaseStats(levelsGained);
            }
        });
    }
    /**
     * Constructor for the Tower class with a price
     * @param resourceAmount Amount of resource able to be loaded onto carts per action
     * @param reloadingSpeed Amount of time it takes to load actions
     * @param level          Level of the towers
     * @param price          Integer for price
     */
    public Tower(int resourceAmount, float reloadingSpeed, int level, String resourceType, int price){
        this.resourceAmount = resourceAmount;
        this.reloadingSpeed = reloadingSpeed;
        this.level.set(level);
        this.resourceType = resourceType;
        this.towerName = resourceType;
        this.price = price;
        this.setSalePrice(level);
        this.level.addListener((observable, oldValue, newValue) -> {
            if (newValue.intValue() > oldValue.intValue()) {
                int levelsGained = newValue.intValue() - oldValue.intValue();
                increaseStats(levelsGained);
                this.setSalePrice(newValue.intValue());
            }
        });

    }
    /**
     * Sets the name of the tower
     * @param name      Specifies what the towerName will be changed to
     */
    public void setName(String name){
        this.towerName = name;
    }

    /**
     * Getter for reload property
     * @return  Reload double property
     */

    public DoubleProperty reloadProgressProperty() {
        return reloadProgress;
    }



    /**
     * Gets the level of the tower
     * @return      returns the towers' level
     */
    public int getLevel() {
        return level.get();
    }



    /**
     * Gets the reloading speed of the tower
     * @return      returns the tower's reloading speed
     */
    public float getReloadingSpeed() {
        return reloadingSpeed;
    }

    /**
     * Gets the amount of resource the tower produces
     * @return      returns the tower's resource amount
     */
    public int getResourceAmount() {
        return resourceAmount;
    }

    /**
     * Gets the tower name
     * @return      returns the towers' name
     */

    public String getTowerName() {
        return this.towerName;
    }

    /**
     * Gets the type of resource the tower produces
     * @return      returns the tower's resource type
     */
    public String getResourceType() {
        return resourceType;
    }

    /**
     * Gets the sale price of the tower
     * @return      returns tower's sale price
     */
    public int getSalePrice() {
        return this.salePrice.get();
    }
    /**
     * Sets the sale price of the tower
     */
    public void setSalePrice(int level) {
        this.salePrice.set((int) (this.price * (.6 * level)));
    }

    /**
     * Getter for last action time
     * @return  Double last action time
     */

    public double getLastActionTime(){
        return lastActionTime;
    }

    /**
     * Sets the tower's resource type
     * @param resourceType      resource type to set the tower's resource type to
     */

    protected void setResourceType(String resourceType){this.resourceType = resourceType;}

    /**
     * Method to increase the resource amount
     * @param increaseResourceAmount        Integer for how much to increase it by
     */
    protected void increaseResourceAmount(int increaseResourceAmount){this.resourceAmount += increaseResourceAmount;}

    /**
     * Method to increase the reloading speed
     * @param increaseReloadingSpeedAmount  Float for how much to increase it in a multiplicative way
     */
    protected void increaseReloadingSpeed(float increaseReloadingSpeedAmount){this.reloadingSpeed *= increaseReloadingSpeedAmount;}


    /**
     * Sets the initial resource amount
     * @param resourceAmount        amount to set resourceAmount to
     */
    public void setInitialResourceAmount(int resourceAmount){this.resourceAmount = resourceAmount;}

    /**
     * Sets the initial reloading speed
     * @param reloadingSpeed        amount to set reloading speed to
     */
    public void setInitialReloadingSpeed(float reloadingSpeed){this.reloadingSpeed = reloadingSpeed;}

    /**
     * Sets the initial level
     * @param level     level to set level to
     */
    public void setInitialLevel(int level) {
        this.level.set(level);
    }


    /**
     * Gets tower's chance of breaking
     * @return      returns tower's chance of breaking
     */
    public double getChanceOfBreaking() {return chanceOfBreaking;}

    /**
     * Sets chance of breaking
     * @param chanceOfBreaking      chance of breaking to set tower's chance of breaking to
     */

    public void setChanceOfBreaking(double chanceOfBreaking){this.chanceOfBreaking = chanceOfBreaking;}

    /**
     * Sets the isTowerBroken
     * @param isTowerBroken     value to set isTowerBroken to
     */
    public void setIsTowerBroken(boolean isTowerBroken){this.isTowerBroken = isTowerBroken;}

    /**
     * Gets the value of isTowerBroken
     * @return      returns value of isTowerBroken
     */

    public boolean getIsTowerBroken(){return this.isTowerBroken;}
    /**
     * Increases xp by xpAmount. If xp>= 100, then level increases, and xp becomes the remainder of xp % 100.
     * @param xpAmount      Amount to increase xp by
     */
    public void increaseXP(int xpAmount) {
        xp += xpAmount;
        if (xp >= 100) {
            int remainder = xp % 100;
            int levelsGained = xp / 100;
            this.level.set(this.level.get() + levelsGained);
            xp = remainder;
        }
    }


    /**
     * Increases the stats of the tower by 20% per level gained.
     * @param levelsGained The number of levels gained.
     */
    private void increaseStats(int levelsGained) {
        for (int i = 0; i < levelsGained; i++) {
            this.resourceAmount += 1;
            this.reloadingSpeed *= 0.95f;
        }
        this.setSalePrice(this.level.get());
    }

    /**
     * Gets tower's xp
     * @return      returns tower xp
     */

    public int getXp(){
        return xp;
    }

    /**
     * Applies upgrade to tower
     * @param upgrade       upgrade to be applied to tower
     */

    public void applyUpgrade(Upgrade upgrade){
        if (upgrade instanceof ChangeResource){
            this.setResourceType(((ChangeResource) upgrade).getChangeResourceName());
        }
        else if (upgrade instanceof IncreaseResource){
            this.increaseResourceAmount(((IncreaseResource) upgrade).getIncreaseResourceAmount());
        }
        else if (upgrade instanceof LevelIncrease){
            this.level.set(this.getLevel() + 1);

        }
        else if (upgrade instanceof FixTower){
            this.isTowerBroken = false;
        }
        else if (upgrade instanceof ReloadingSpeedIncrease reloadingSpeedUpgrade){
            this.increaseReloadingSpeed(reloadingSpeedUpgrade.getReloadingSpeedIncreaseAmount());
        }
    }

    /**
     * Method to check and update the reload progress of the tower. If the time of last action
     * of tower is greater than the reloading speed, then the reload progress and last action time
     * of tower is set to 0.
     * @param deltaTime     interval of ticks
     * @param cart      cart the tower fills
     */

    public void unload(double deltaTime, Cart cart) {
        if (!isTowerBroken) {
            lastActionTime += deltaTime;
            reloadProgress.set(lastActionTime / reloadingSpeed);
            if (lastActionTime >= reloadingSpeed) {
                unload(cart);
                lastActionTime = 0;
                reloadProgress.set(0);
            }
        }
    }


    /**
     * Method to make a tower unload resource into cart
     * @param cart      Cart to unload resource into
     */
    public void unload(Cart cart){
        if ((cart.getCurrentFill() + this.resourceAmount) <= cart.getSize()) {
            cart.setCurrentFill(cart.getCurrentFill() + this.resourceAmount);
        } else {
            cart.setCurrentFill(cart.getSize());
        }
    }

    /**
     * Method to reset the reload of the tower
     */
    public void resetTowerReload(){
        lastActionTime = 0;
        reloadProgress.set(lastActionTime / reloadingSpeed);
    }


}
