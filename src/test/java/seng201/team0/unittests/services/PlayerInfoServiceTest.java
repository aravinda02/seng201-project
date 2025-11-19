package seng201.team0.unittests.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.items.Upgrades.*;
import seng201.team0.models.items.towers.CoalTower;
import seng201.team0.models.items.towers.Tower;
import seng201.team0.services.PlayerInfoService;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerInfoServiceTest {
    PlayerInfoService testService;

    @BeforeEach
    public void setUpTests() {
        testService = new PlayerInfoService();
        PlayerInfoService.setInstance(testService);
    }

    @Test
    public void testSingletonInstance() {
        PlayerInfoService testInfoService = PlayerInfoService.getInstance();
        Assertions.assertEquals(testInfoService, testService);
    }

    @Test
    public void testSetNameDelegation() {
        testService.setName("George");
        Assertions.assertEquals(testService.getName(), "George");
    }

    @Test
    public void testSetDifficultyDelegation() {
        testService.setDifficulty("Hard");
        Assertions.assertEquals(testService.getDifficulty(), "Hard");
    }

    @Test
    public void testAddAndRemoveChangeResourceUpgrade() {
        Upgrade testUpgrade = new ChangeResource(50);
        testService.addUpgrade(testUpgrade);
        assertTrue(testService.getUpgrades().contains(testUpgrade));

        testService.removeUpgrade(testUpgrade);
        assertFalse(testService.getUpgrades().contains(testUpgrade));
    }

    @Test
    public void testAddAndRemoveIncreaseResourceUpgrade() {
        Upgrade testUpgrade = new IncreaseResource(50, 50);
        testService.addUpgrade(testUpgrade);
        assertTrue(testService.getUpgrades().contains(testUpgrade));

        testService.removeUpgrade(testUpgrade);
        assertFalse(testService.getUpgrades().contains(testUpgrade));
    }

    @Test
    public void testAddAndRemoveLevelIncreaseUpgrade() {
        Upgrade testUpgrade = new LevelIncrease(50);
        testService.addUpgrade(testUpgrade);
        assertTrue(testService.getUpgrades().contains(testUpgrade));

        testService.removeUpgrade(testUpgrade);
        assertFalse(testService.getUpgrades().contains(testUpgrade));
    }

    @Test
    public void testAddAndRemoveFixTowerUpgrade() {
        Upgrade testUpgrade = new FixTower(50);
        testService.addUpgrade(testUpgrade);
        assertTrue(testService.getUpgrades().contains(testUpgrade));

        testService.removeUpgrade(testUpgrade);
        assertFalse(testService.getUpgrades().contains(testUpgrade));
    }

    @Test
    public void testAddAndRemoveReloadingSpeedIncreaseUpgrade() {
        Upgrade testUpgrade = new ReloadingSpeedIncrease(50, 50);
        testService.addUpgrade(testUpgrade);
        assertTrue(testService.getUpgrades().contains(testUpgrade));

        testService.removeUpgrade(testUpgrade);
        assertFalse(testService.getUpgrades().contains(testUpgrade));
    }

    @Test
    public void testCanMakePurchase() {
        testService.setMoney(100);
        boolean testPurchase = testService.makePurchase(90);
        assertEquals(true, testPurchase);
    }

    @Test
    public void testCantMakePurchase() {
        testService.setMoney(100);
        boolean testPurchase = testService.makePurchase(110);
        assertEquals(false, testPurchase);
    }

    @Test
    public void testAddTower() {
        Tower testTower = new CoalTower(50);
        assertTrue(testService.getTowers().isEmpty(), "Tower list should be empty initially.");

        testService.addTower(testTower);

        assertEquals(1, testService.getTowers().size(), "There should be one tower in the list.");
        assertTrue(testService.getTowers().contains(testTower), "The list should contain the added tower.");
    }
    @Test
    public void testCleanPlayerTowers(){
        for (int i = 0; i < 5; i++) {
            Tower testTower = new CoalTower(50);
            testService.addTower(testTower);
        }
        assertFalse(testService.getTowers().isEmpty());
        testService.cleanPlayerTowers();
        assertTrue(testService.getTowers().isEmpty());
    }

    @Test
    public void testEnsureActiveTowers(){
        for (int i = 0; i < 7; i++) {
            Tower testTower = new CoalTower(50);
            testService.addTower(testTower);
        }
        assertEquals(7, testService.getTowers().size());
        assertTrue(testService.getMainPlayerTowers().isEmpty());
        testService.ensureActiveTowers();
        assertFalse(testService.getMainPlayerTowers().isEmpty());
        assertEquals(5, testService.getMainPlayerTowers().size());
    }
    @Test
    public void testEnsureActiveTowersWithEmptyOwnedTowers(){
        testService.ensureActiveTowers();
        assertTrue(testService.getMainPlayerTowers().isEmpty());
    }
}