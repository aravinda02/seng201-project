package seng201.team41.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Cart;
import seng201.team0.services.GameManager;
import seng201.team0.models.Round;
import seng201.team0.services.RoundService;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class RoundTest {
    private Round round;
    private ArrayList<Cart> cartsInRound;
    private GameManager testGameManager;

    @BeforeEach
    public void setUp() {
        testGameManager = GameManager.createTestInstance();
        cartsInRound = new ArrayList<>();
        cartsInRound.add(new Cart(testGameManager,100,"Wood", 100, 50));
        cartsInRound.add(new Cart(testGameManager,100,"Wood", 100, 50));
        cartsInRound.add(new Cart(testGameManager,100,"Wood", 100, 50));

        round = new Round(1, 500.0, "High Wind", cartsInRound);
    }
    @Test
    public void testRoundInitialization() {
        assertEquals(1, round.getRoundNumber());
        assertEquals(500.0, round.getMapLength(), 0.001);
        assertEquals("High Wind", round.getMapModifier());
        assertNotNull(round.getCartsInRound());
        assertEquals(3, round.getCartsInRound().size());
    }

    @Test
    public void testMakeCartTypeString(){
        ArrayList<Cart> testCartArray = new ArrayList<>();
        testCartArray.add(new Cart(testGameManager,3,"Wood", 1f, 100));
        Round testRound = new Round(1, 10.0f, "", testCartArray);
        String cartTypeString;
        cartTypeString = RoundService.getInstance().makeCartTypeString(testRound);
        assertEquals(" 1 cart of type: Wood", cartTypeString);
    }
}
