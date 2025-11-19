package seng201.team41.unittests.models;
import static org.junit.jupiter.api.Assertions.*;

import javafx.fxml.FXML;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.PlayerInfo;
import seng201.team0.models.items.Upgrades.*;
import seng201.team0.models.items.towers.CoalTower;
import seng201.team0.models.items.towers.FoodTower;
import seng201.team0.models.items.towers.Tower;

import java.util.ArrayList;


public class PlayerInfoTest {

    private PlayerInfo testPlayerInfo;
    @BeforeEach
    public void setUpTests(){
        testPlayerInfo = new PlayerInfo();
    }
    @Test
    public void testPlayerInfoValidString(){
        String validName = "ArAvind 43";
        testPlayerInfo.setName(validName);
        assertEquals(validName,
                testPlayerInfo.getName());
    }

    @Test
    public void testPlayerInfoThrowsExceptionShortString(){
        String shortName = "ab";
        try{
            testPlayerInfo.setName(shortName);
        }
        catch (IllegalArgumentException e){
            assertEquals("Name is not valid", e.getMessage());
        }
    }

    @Test
    public void testPlayerInfoThrowsExceptionLongString(){
        String longName = "thistringisgreaterthan15characterslong";
        try{
            testPlayerInfo.setName(longName);
        }
        catch (IllegalArgumentException e){
            assertEquals("Name is not valid", e.getMessage());
        }
    }

    @Test
    public void testPlayerInfoThrowsExceptionSpecialCharacters(){
        String specialName = "Abab#$@";
        try{
            testPlayerInfo.setName(specialName);
        }
        catch (IllegalArgumentException e){
            assertEquals("Name is not valid", e.getMessage());
        }
    }

    @Test
    public void testSetDifficulty(){
        String difficulty = "Hard";
        testPlayerInfo.setDifficulty(difficulty);
        assertEquals(difficulty, testPlayerInfo.getDifficulty());
    }
    @Test
    public void testAddTower(){
        Tower testTower = new FoodTower();
        testPlayerInfo.addTower(testTower);
        Assertions.assertTrue(testPlayerInfo.getPlayerTowers().contains(testTower), "testTower in Player Info");
    }
    @Test
    public void testAddEleventhTower(){
        Tower testTower = new FoodTower();
        int maxTowers = 10;

        for (int i = 0; i < maxTowers; i++) {
            testPlayerInfo.addTower(new FoodTower());
        }

        Exception exception = assertThrows(IllegalStateException.class, () -> {
            testPlayerInfo.addTower(testTower);
        });

    }
    @FXML
    public void testAddUpgrade(){
        Upgrade changeResource = new ChangeResource(200);
        Upgrade increaseResource = new IncreaseResource(200, 200);
        Upgrade levelIncrease = new LevelIncrease(200);
        Upgrade placeHolder = new FixTower(200);
        Upgrade reloadingSpeedIncrease = new ReloadingSpeedIncrease(200, 200);
        testPlayerInfo.addUpgrade(changeResource);
        testPlayerInfo.addUpgrade(increaseResource);
        testPlayerInfo.addUpgrade(levelIncrease);
        testPlayerInfo.addUpgrade(placeHolder);
        testPlayerInfo.addUpgrade(reloadingSpeedIncrease);
        Assertions.assertEquals(testPlayerInfo.getPlayerUpgrades().size(), 5);
    }
    @Test
    public void testRemoveChangeResourceUpgrade(){
        Upgrade changeResource = new ChangeResource(200);
        testPlayerInfo.addUpgrade(changeResource);
        testPlayerInfo.removeChangeResourceUpgrade();
        Assertions.assertEquals(testPlayerInfo.getPlayerUpgrades().size(), 0);
    }

    @Test
    public void testRemoveIncreaseResourceUpgrade(){
        Upgrade increaseResource = new IncreaseResource(200, 200);
        testPlayerInfo.addUpgrade(increaseResource);
        testPlayerInfo.removeIncreaseResourceUpgrade();
        Assertions.assertEquals(testPlayerInfo.getPlayerUpgrades().size(), 0);
    }

    @Test
    public void testRemoveLevelIncreaseUpgrade(){
        Upgrade levelIncrease = new LevelIncrease( 200);
        testPlayerInfo.addUpgrade(levelIncrease);
        testPlayerInfo.removeLevelIncreaseUpgrade();
        Assertions.assertEquals(testPlayerInfo.getPlayerUpgrades().size(), 0);
    }

    @Test
    public void testRemoveFixTowerUpgrade(){
        Upgrade placeHolder = new FixTower( 200);
        testPlayerInfo.addUpgrade(placeHolder);
        testPlayerInfo.removeFixTowerUpgrade();
        Assertions.assertEquals(testPlayerInfo.getPlayerUpgrades().size(), 0);
    }

    @Test
    public void testRemoveReloadingSpeedIncrease(){
        Upgrade reloadingSpeedIncrease = new ReloadingSpeedIncrease( 200 ,200);
        testPlayerInfo.addUpgrade(reloadingSpeedIncrease);
        testPlayerInfo.removeReloadingSpeedIncreaseUpgrade();
        Assertions.assertEquals(testPlayerInfo.getPlayerUpgrades().size(), 0);
    }

    @Test
    public void testResetPlayerInfo(){
        testPlayerInfo.setDifficulty("Hard");
        testPlayerInfo.addTower(new FoodTower());
        testPlayerInfo.addTower(new FoodTower());
        testPlayerInfo.addUpgrade(new IncreaseResource(50, 50));
        testPlayerInfo.setRounds(5);
        testPlayerInfo.setMoney(1000);

        testPlayerInfo.resetPlayerState();

        assertEquals("Easy", testPlayerInfo.getDifficulty(), "Difficulty should be reset to 'Easy'");

        assertTrue(testPlayerInfo.getPlayerTowers().isEmpty(), "Player towers should be cleared");

        assertTrue(testPlayerInfo.getMainPlayerTowers().isEmpty(), "Main player towers should be cleared");

        assertTrue(testPlayerInfo.getPlayerUpgrades().isEmpty(), "Player upgrades should be cleared");

        assertEquals(0, testPlayerInfo.getRounds(), "Rounds should be reset to 0");

        assertEquals(600, testPlayerInfo.getMoney(), "Money should be reset to 600");

        assertEquals(0, testPlayerInfo.getTotalMoneyEarned(), "Total money earned should be reset to 0");
    }

    @Test
    void testSetMainPlayerTowersWithEmptyPlayerPickedAndNonEmptyPlayerTowers() {
        testPlayerInfo.addTower(new CoalTower(50));
        testPlayerInfo.addTower(new CoalTower(50));
        testPlayerInfo.addTower(new CoalTower(50));

        ArrayList<Tower> playerPickedTowers = new ArrayList<>();
        testPlayerInfo.setMainPlayerTowers(playerPickedTowers);

        assertEquals(testPlayerInfo.getPlayerTowers().size(), testPlayerInfo.getMainPlayerTowers().size(),
                "The size of mainPlayerTowers should be equal to playerTowers");
        assertTrue(testPlayerInfo.getMainPlayerTowers().containsAll(testPlayerInfo.getPlayerTowers()),
                "mainPlayerTowers should contain all towers from playerTowers");

    }

    @Test
    void testSetMainPlayerTowersWithBothListsEmpty() {
        testPlayerInfo.setMainPlayerTowers(new ArrayList<>());
        assertTrue(testPlayerInfo.getMainPlayerTowers().isEmpty(), "Main player towers should remain empty");
    }

    @Test
    void testSetMainPlayerTowersWithNonEmptyPlayerPicked() {
        ArrayList<Tower> playerPickedTowers = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            playerPickedTowers.add(new FoodTower());
        }

        testPlayerInfo.setMainPlayerTowers(playerPickedTowers);

        assertEquals(5, testPlayerInfo.getMainPlayerTowers().size(),
                "Main player towers should have five towers from playerPickedTowers");
        assertTrue(testPlayerInfo.getMainPlayerTowers().containsAll(playerPickedTowers.subList(0, 5)),
                "Main player towers should have the first five towers from playerPickedTowers");
    }
}
