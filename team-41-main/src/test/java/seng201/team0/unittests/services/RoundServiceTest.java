package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Cart;
import seng201.team0.models.Round;
import seng201.team0.services.GameManager;
import seng201.team0.services.RoundParams;
import seng201.team0.services.RoundService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RoundServiceTest {
    private RoundService roundService;
    private GameManager gameManager;
    private Round round;
    @BeforeEach
    public void init(){
        gameManager = GameManager.createTestInstance();
        gameManager.startNewRound();
        roundService = RoundService.createTestInstance(gameManager);
        RoundService.setInstance(roundService);
    }
    private Round setUpSingleRound(String modifier) {
        RoundParams roundParams = new RoundParams(
                1,
                10f,
                modifier,
                new ArrayList<>(Arrays.asList(
                        new Cart(gameManager, 100, "Wood", 0.5f, 50),
                        new Cart(gameManager, 100, "Coal", 0.5f, 50)
                ))
        );
        Round round = roundService.createRound(
                roundParams.getRoundNumber(),
                roundParams.getMapLength(),
                roundParams.getMapModifier(),
                roundParams.getCarts()
        );

        return round;
    }


    @Test
    public void testMakeMapInfoString() {
        round = setUpSingleRound("Forest");
        String expected = "Map Length: 10.0m, Map Modifier: Forest";
        String actual = roundService.makeMapInfoString(round);
        assertEquals(expected, actual);
    }
    @Test
    public void testMakeMapInfoStringNoModifier(){
        round = setUpSingleRound("");
        String expected = "Map Length: 10.0m";
        String actual = roundService.makeMapInfoString(round);
        assertEquals(expected,actual);
    }
    @Test
    public void testMakeCartTypeStringMultipleTypes(){
        round = setUpSingleRound("");
        String expected = "2 carts of types: Wood Coal";
        String actual = roundService.makeCartTypeString(round);
        assertEquals(expected, actual);
    }
    @Test
    public void removeCartFromRound(){
        List<Cart> cartsInRound = roundService.getCartsForRound(2);
        roundService.removeCartFromRound(roundService.getCartsForRound(2).get(1), 2);
        List<Cart> afterRemoval = roundService.getCartsForRound(2);
        assertTrue(cartsInRound.size() > afterRemoval.size());
    }



}
