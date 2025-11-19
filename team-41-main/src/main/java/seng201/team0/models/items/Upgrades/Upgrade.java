package seng201.team0.models.items.Upgrades;


import seng201.team0.models.items.Item;

/**
 * Class to hold the different types of upgrades a tower can have
 */
public class Upgrade extends Item {

    /**
     * ChangeResource to store a variable of type changeResource
     */
    protected ChangeResource changeResource;

    /**
     * Sets the upgrade's resource type that will change the tower
     * as well as the cost
     * @param resourceChange        Tower's new resource type
     */
    public void setResourceToChangeTo(String resourceChange){
        changeResource.setResourceToChangeTo(resourceChange);
    }




}
