package ai.ravi.hand.cricket;

import java.security.SecureRandom;

public class BasicPlayer extends Player {

    private final SecureRandom random = new SecureRandom();

    public BasicPlayer(String name) {
        super(name);
    }

    @Override
    public int score() {
        return random.nextInt(0, 7);
    }


    @Override
    public String toString() {
        return "BasicPlayer{" +
                "name='" + super.getName() + '\'' +
                ", runsScored=" + super.getTotalRuns() +
                '}';
    }


}
