package ai.ravi.hand.cricket;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class GameTest {


    @Test
    void canPlay() {
        Player ravi = new BasicPlayer("ravi");
        Player virat = new BasicPlayer("virat");
        final Game game = new Game(ravi, virat);
        Player winner = game.play();
        System.out.println("Winner:");
        System.out.println(winner);
        assertNotNull(winner);
        assertNotNull(winner.getName());
        System.out.println("Player scores:");
        System.out.println(game.getPlayers());
    }

    @Test
    void playWithHardHitterAndBasicPlayer() {
        final Player ravi = new HardHitter("ravi");
        final Player virat = new BasicPlayer("virat");
        final Game game = new Game(ravi, virat);
        Player winner = game.play();
        System.out.println("Winner: ");
        System.out.println(winner);
        assertNotNull(winner);
        assertNotNull(winner.getName());
        System.out.println("Player scores:");
        System.out.println(game.getPlayers());
    }
}
