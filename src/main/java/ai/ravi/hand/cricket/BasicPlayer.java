package ai.ravi.hand.cricket;

import java.security.SecureRandom;

public class BasicPlayer implements Player {

    private final String name;

    private int runsScored= 0;

    private final SecureRandom random = new SecureRandom();

    public BasicPlayer(String name) {
        this.name = name;
    }

    @Override
    public void addRuns(int runs) {
        runsScored += runs;
    }

    @Override
    public int score() {
        return random.nextInt(0, 7);
    }

    public int getTotalRuns() {
        return runsScored;
    }

    @Override
    public String toString() {
        return "BasicPlayer{" +
                "name='" + name + '\'' +
                ", runsScored=" + runsScored +
                '}';
    }

    public String getName() {
        return this.name;
    }
}
