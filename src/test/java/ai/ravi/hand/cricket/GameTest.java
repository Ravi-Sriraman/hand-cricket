package ai.ravi.hand.cricket;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        Player ravi = new BasicPlayer("ravi");
        Player virat = new BasicPlayer("virat");
        game = new Game(ravi, virat);
    }

    @Test
    void canPlay() {
        Player winner = game.play();
        System.out.println(winner);
        assertNotNull(winner);
        assertNotNull(winner.getName());
        System.out.println("Player scores:");
        System.out.println(game.getPlayers());
    }
}
