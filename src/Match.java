public class Match {
    private final Score score;

    public Match(int homeGoals, int awayGoals) {
        score = new Score(homeGoals, awayGoals);
    }

    public void showScore() {
        System.out.println(score.homeGoals + ":" + score.awayGoals);
    }

    private class Score {
        private int homeGoals;
        private int awayGoals;

        public Score(int homeGoals, int awayGoals) {
            this.homeGoals = homeGoals;
            this.awayGoals = awayGoals;
        }
    }
}
