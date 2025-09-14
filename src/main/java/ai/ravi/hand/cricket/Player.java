package ai.ravi.hand.cricket;

public abstract class Player {

    private int totalRuns;

    private final String name;

    public Player(String name) {
        this.name = name;
    }

    public void addRuns(int runs){
        totalRuns += runs;
    }

    abstract int score();

    public int getTotalRuns() {
        return totalRuns;
    }

    String getName(){
        return name;
    }
}
