public class Teams {
    private String teamName;
    private int teamWins;
    private int teamScore;

    public Teams(String name){
        teamName = name;
        teamWins = 0;
    }

    public int getWins(){
        return teamWins;
    }

    public void addWins(){
        teamWins++;
    }

    public String getTeamName(){
        return teamName;
    }

    public String toString(){
        return teamName + " " + teamWins;
    }
}
