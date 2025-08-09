package gamescoreproject;
class GameScore {
    String playerName;
    int score;

    GameScore(String name, int score) {
        this.playerName = name;
        this.score = score;
    }

    void compareScore(GameScore otherPlayer) {
        if (this.score > otherPlayer.score) {
            System.out.println(this.playerName + " wins with score " + this.score);
        } else if (this.score < otherPlayer.score) {
            System.out.println(otherPlayer.playerName + " wins with score " + otherPlayer.score);
        } else {
            System.out.println("It's a tie! Both scored " + this.score);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        GameScore player1 = new GameScore("Alice", 85);
        GameScore player2 = new GameScore("Bob", 90);

        player1.compareScore(player2);
    }
}