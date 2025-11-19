package seng201.team0.models.items.Upgrades;


/**
 * Class to for an Upgrade of type IncreaseResource
 */
public class ChangeResource extends Upgrade {

    /**
     * String to hold the resource the upgrade will change to
     */
    String resourceToChangeTo;


    /**
     * Constructor
     * @param price     price of the upgrade
     */
    public ChangeResource(int price){
        this.price = price;
    }

    /**
     * Setter for the resourceToChangeTo
     * @param resourceToChangeTo        Tower's new resource type
     */
    public void setResourceToChangeTo(String resourceToChangeTo){this.resourceToChangeTo = resourceToChangeTo;}


    /**
     * Getter for the resourceToChangeTo
     * @return      Returns the resourceToChangeTo
     */
    public String getChangeResourceName(){return this.resourceToChangeTo;}



}
