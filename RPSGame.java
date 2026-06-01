public class RPSGame
{
    private static int totalGamesPlayed = 0;
    private static int totalUserGameWins = 0;
    private static int totalComputerGameWins = 0;
    
    private int userRoundWins;
    private int computerRoundWins;
    private int roundsNeededToWin;
    
    public RPSGame(int roundsToWin) {
        userRoundWins = 0;
        computerRoundWins = 0;
        roundsNeededToWin = roundsToWin;
        totalGamesPlayed++;
    }
    
    public static String getRandomChoice() {
        int random = Randomizer.nextInt(0, 2);
        
        if (random == 0) {
            return "rock";
        }
        else if (random == 1) {
            return "paper";
        }
        else {
            return "scissors";
        }
    }
    
    public static void printOverallStats() {
        System.out.println("Overall Game Statistics:");
        System.out.println("Total Games Played: " + totalGamesPlayed);
        System.out.println("User Game Wins: " + totalUserGameWins);
        System.out.println("Computer Game Wins: " + totalComputerGameWins);
    }
    
    public String playRound(String userChoice) {
        String computerChoice = getRandomChoice();
        
        System.out.println("Computer chose: " + computerChoice);
        
        String winner = determineRoundWinner(userChoice, computerChoice);
        
        if (winner.equals("user")) {
            userRoundWins++;
            return "User wins this round!";
            
        }
        else if (winner.equals("computer")) {
            computerRoundWins++;
            return "Computer wins this round!";
        }
        else {
            return "This round is a tie!";
        }
    }
    
    public String determineRoundWinner(String user, String computer) {
        if (user.equals(computer)) {
            return "tie";
        }
        
        if (user.equals("rock") && computer.equals("scissors")) {
            return "user";
        }
        else if (user.equals("scissors") && computer.equals("paper")) {
            return "user";
        }
        else if (user.equals("paper") && computer.equals("rock")) {
            return "user";
        }
        else {
            return "computer";
        }
    }
    public boolean hasGameWinner() {
        return userRoundWins >= roundsNeededToWin || computerRoundWins>= roundsNeededToWin;
    }
    
    public String getGameWinnerMessage() {
        if (userRoundWins > computerRoundWins) {
            totalUserGameWins++;
            return "Congratulations! You won the game!";
        }
        else {
            totalComputerGameWins++;
            return "Game over! The computer wins.";
        }
    }
    
    public void printCurrentGameScore() {
        System.out.println("Current Game Score - User: " + userRoundWins + " Computer: " + computerRoundWins);
    }
    
}
