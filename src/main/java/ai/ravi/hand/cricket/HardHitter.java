package ai.ravi.hand.cricket;

import java.security.SecureRandom;

public class HardHitter extends Player {

    private final SecureRandom random = new SecureRandom();

    public HardHitter(String name) {
        super(name);
    }

    @Override
    int score() {
        return random.nextInt(4, 7);
    }

    @Override
    public String toString() {
        return "HardHitter{" +
                "name=" + super.getName() +
                "score=" + super.getTotalRuns() +
                '}';
    }
}
