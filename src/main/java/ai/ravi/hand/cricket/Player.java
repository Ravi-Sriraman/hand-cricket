package ai.ravi.hand.cricket;

public interface Player {
    void addRuns(int runs);

    int score();

    int getTotalRuns();

    String getName();
}
