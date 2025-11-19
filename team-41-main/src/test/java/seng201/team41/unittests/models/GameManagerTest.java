package seng201.team41.unittests.models;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.gui.GameplayController;
import seng201.team0.models.items.towers.CoalTower;
import seng201.team0.models.items.towers.Tower;
import seng201.team0.services.GameManager;
import seng201.team0.services.PlayerInfoService;


import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class GameManagerTest {
    private GameManager gameManager;
    private PlayerInfoService testInfoService;
    private GameplayController gameplayController;

    @BeforeEach
    public void init() {
        gameManager = GameManager.createTestInstance();
        testInfoService = new PlayerInfoService();
        PlayerInfoService.setInstance(testInfoService);
        testInfoService = PlayerInfoService.getInstance();
        gameManager.setPlayerInfoService(testInfoService);
        new GameplayController(gameManager);

    }


    @Test
    public void testCalculateRemainingRounds() {

        int totalRounds = 10;
        testInfoService.setRounds(totalRounds);

        int currentRound = 5;
        gameManager.setCurrentRound(currentRound);

        int remainingRounds = gameManager.calculateRemainingRounds();

        assertEquals(testInfoService.getRounds() - gameManager.getCurrentRound(), remainingRounds);

        gameManager.setRemainingRounds();
        assertEquals(testInfoService.getRounds() - gameManager.getCurrentRound(), gameManager.getRemainingRounds());
    }

    @Test
    public void testInitializeCarts() {

    }

    @Test
    public void testStartNewRound() {
        int testCurrentRound = gameManager.getCurrentRound();
        int testRemainingRound = gameManager.getRemainingRounds();
        gameManager.startNewRound();
        assertNotNull(gameManager.getRounds());
        assertEquals(testCurrentRound + 1, gameManager.getCurrentRound());
        assertEquals(testRemainingRound -1, gameManager.getRemainingRounds());

        ArrayList<Tower> towers = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            towers.add(new CoalTower()); // Assume Tower is a class that you can instantiate
        }
        for (Tower tower : towers) {
            testInfoService.addTower(tower);
            assertEquals(0, tower.getXp());
        }


        gameManager.startNewRound();

        for (Tower tower : testInfoService.getTowers()) {
            assertEquals(50, tower.getXp());
        }
        //test randomness independently
    }


}
