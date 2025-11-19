package seng201.team41.unittests.models.towersTests;

import org.junit.jupiter.api.Test;
import seng201.team0.models.Cart;
import seng201.team0.models.items.Upgrades.*;
import seng201.team0.models.items.towers.CoalTower;
import seng201.team0.models.items.towers.Tower;
import seng201.team0.services.GameManager;

import static org.junit.jupiter.api.Assertions.*;

public class TowersTest {

    @Test
    public void applyLevelUpTest(){
        Tower testCoalTower = new CoalTower();
        int initialLevel = testCoalTower.getLevel();
        Upgrade testUpgrade = new LevelIncrease(1);

        testCoalTower.applyUpgrade(testUpgrade);
        assertEquals(initialLevel + 1, testCoalTower.getLevel());
    }

    @Test
    public void testApplyReloadingSpeedIncreaseTest(){
        Tower testCoalTower = new CoalTower();
        float initialSpeed = testCoalTower.getReloadingSpeed();
        ReloadingSpeedIncrease testUpgrade = new ReloadingSpeedIncrease(1.1f, 1);


        testCoalTower.applyUpgrade(testUpgrade);
        System.out.println(testCoalTower.getReloadingSpeed());
        assertEquals(initialSpeed * testUpgrade.getReloadingSpeedIncreaseAmount(), testCoalTower.getReloadingSpeed());
    }
    @Test
    public void testApplyIncreaseResourceTest(){
        Tower testCoalTower = new CoalTower();
        int initialResourceAmount = testCoalTower.getResourceAmount();
        IncreaseResource testUpgrade = new IncreaseResource(5,1);
        testCoalTower.applyUpgrade(testUpgrade);
        assertEquals(initialResourceAmount + testUpgrade.getIncreaseResourceAmount(), testCoalTower.getResourceAmount());
    }


    @Test
    public void testIncreaseXPTestAndStatIncrease(){
        Tower testCoalTower = new CoalTower();
        int initialResourceAmount = testCoalTower.getResourceAmount();
        float initialReloadingSpeed = testCoalTower.getReloadingSpeed();

        int expectedResourceAmount = initialResourceAmount + 2;
        float expectedReloadingSpeed = initialReloadingSpeed * 0.95f * 0.95f;

        testCoalTower.increaseXP(200);

        int level = testCoalTower.getLevel();
        assertEquals(3, level);

        int resourceAmount = testCoalTower.getResourceAmount();
        assertEquals(expectedResourceAmount, resourceAmount);

        float reloadingSpeed = testCoalTower.getReloadingSpeed();
        assertEquals(expectedReloadingSpeed, reloadingSpeed, 0.0001);
    }
    @Test
    public void testUpdateWhenTowerIsBroker(){
        Tower testCoalTower = new CoalTower();
        Cart testCart = new Cart(GameManager.createTestInstance(), 100, "Coal", 1, 100);
        testCoalTower.setIsTowerBroken(true);
        testCoalTower.unload(100, testCart);
        assertFalse(testCoalTower.getLastActionTime() > 0);
    }
    @Test
    public void testUpdateWhenTowerNotBroken(){
        Tower testCoalTower = new CoalTower();
        Cart testCart = new Cart(GameManager.createTestInstance(), 100, "Coal", 1, 100);
        testCoalTower.setIsTowerBroken(false);
        testCoalTower.unload(0.1, testCart);
        assertTrue(testCoalTower.getLastActionTime() > 0);
    }
    @Test
    public void testUpdateWhenTowerIsFinishedReloading(){
        Tower testCoalTower = new CoalTower();
        Cart testCart = new Cart(GameManager.createTestInstance(), 100, "Coal", 1, 100);
        testCoalTower.setIsTowerBroken(false);
        testCoalTower.unload(testCoalTower.getReloadingSpeed()+0.1, testCart);
        assertTrue(testCart.getCurrentFill() > 0);
    }
    @Test
    public void testUpdateWhenTowerIsReloading(){
        Tower testCoalTower = new CoalTower();
        Cart testCart = new Cart(GameManager.createTestInstance(), 100, "Coal", 1, 100);
        testCoalTower.setIsTowerBroken(false);
        testCoalTower.unload(testCoalTower.getReloadingSpeed()+0.1, testCart);
        assertEquals(testCoalTower.getResourceAmount(), testCart.getCurrentFill());

        testCoalTower.unload(0.1, testCart);
        assertEquals(testCoalTower.getResourceAmount(), testCart.getCurrentFill());
    }
    @Test
    public void testApplyUpgradeChangeResourceUpgrade(){
        Tower testCoalTower = new CoalTower();
        Upgrade testChangeResourceUpgrade = new ChangeResource(1);
        testChangeResourceUpgrade.setResourceToChangeTo("Water");
        testCoalTower.applyUpgrade(testChangeResourceUpgrade);
        assertTrue(testCoalTower.getResourceType() == "Water");
    }
    @Test
    public void testApplyUpgradeFixTower(){
        Tower testCoalTower = new CoalTower();
        Upgrade testChangeResourceUpgrade = new FixTower(1);
        testCoalTower.setIsTowerBroken(true);
        testCoalTower.applyUpgrade(testChangeResourceUpgrade);
        assertFalse(testCoalTower.getIsTowerBroken());
    }

    @Test
    public void testSetSalePrice(){
        Tower testCoalTower = new CoalTower(50);
        Upgrade levelUpUpgrade = new LevelIncrease(49);
        testCoalTower.applyUpgrade(levelUpUpgrade);
        assertEquals(50 * (0.6 * testCoalTower.getLevel()), testCoalTower.getSalePrice());
    }
    @Test
    public void testTowerReloadReset(){
        Tower testCoalTower = new CoalTower(50);
        Cart testCart = new Cart(GameManager.createTestInstance(), 100, "Coal", 1, 1);
        testCoalTower.unload(.5,testCart);
        assertNotEquals(0, testCoalTower.reloadProgressProperty().getValue());
        testCoalTower.resetTowerReload();
        assertEquals(0, testCoalTower.reloadProgressProperty().getValue());

    }
}
