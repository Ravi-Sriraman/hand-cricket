package ai.ravi.hand.cricket;

import java.util.List;

public class Game {

    private final Player player1;
    private final Player player2;
    private Player batter;
    private Player bowler;

    public Game(final Player player1, final Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        batter = player1;
        bowler = player2;
    }

    public Player play() {
        Player winner;
        int outs = 0;
        while (outs < 2) {
            int batterRuns = batter.score();
            int bowlerRuns = bowler.score();
            if (batterRuns == bowlerRuns) {
                Player temp = batter;
                batter = bowler;
                bowler = temp;
                outs++;
            } else {
                batter.addRuns(batterRuns);
            }
        }

        return player1.getTotalRuns() > player2.getTotalRuns() ? player1 : player2;
    }

    public List<Player> getPlayers() {
        return List.of(player1, player2);
    }
}
