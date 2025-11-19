package seng201.team41.unittests.models;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Cart;
import seng201.team0.models.Round;
import seng201.team0.services.GameManager;
import seng201.team0.services.RoundService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;


public class CartTest {

    private Cart testCart;


    @Test
    public void testUpdateFillPercentage(){
        testCart = new Cart(GameManager.createTestInstance(), 0, "Coal", 12, 0);
        testCart.setCurrentFill(20);
        testCart.setSize(10);
        testCart.updateFillPercentage();
        assertEquals(2.0 , testCart.fillLevelProperty().get());
    }

    @Test
    public void testUpdateTrackDistanceTravelled(){
        testCart = new Cart(GameManager.createTestInstance(), 0, "Coal", 12, 0);
        FakeRoundService testRoundService = new FakeRoundService(); //Using FakeRoundService as roundService class not important, all we want is trackDistance.
        testCart.setSpeed(2.0F);
        testCart.updateTrackDistanceTravelled(2, testRoundService);
        assertEquals(4.0, testCart.getTrackDistance());
    }

    @Test
    public void testUpdateTrackProgress(){
        testCart = new Cart(GameManager.createTestInstance(), 0, "Coal", 12, 0);
        FakeRoundService testRoundService = new FakeRoundService();
        testCart.updateTrackDistanceTravelled(2, testRoundService);
        assertEquals(1, testCart.trackProgressProperty().get());
    }


}


/**
 * Class to mimic RoundService without using instance of GameManager for testing purposes.
 */

class FakeRoundService extends RoundService{
    public FakeRoundService(){
        super(GameManager.createTestInstance());
        return;
    }


    public double getTrackDistanceForRound(){
        ArrayList<Cart> fakeCartList = new ArrayList<>();
        Cart fakeCart = new Cart(GameManager.createTestInstance(), 0, "Coal", 12, 0);
        fakeCartList.add(fakeCart);
        Round round = new Round(3, 4,"Easy", fakeCartList);
        Map<Integer, Round> rounds = new HashMap<>();
        rounds.put(3, round);
        int currentRound = 3;
        return rounds.get(currentRound).getMapLength();
    }
}
