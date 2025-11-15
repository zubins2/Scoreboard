import java.io.File;
import java.util.Arrays;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class Main
{
    public static void main(String[] args) throws FileNotFoundException
    {
        File f = new File("Scoreboard.txt");
        Scanner s = new Scanner(f);
        String x = "";
        Teams[] teamsArray;
        teamsArray = new Teams[7];
        int numTeams = 0;

        while (s.hasNext())
        {
            for (int i = 0; i < 2; i++) {
                String y = s.next();
                if (!x.contains(y)) {
                    x += y;
                    teamsArray[numTeams] = new Teams(y);
                    numTeams++;
                }
            }
            s.nextLine();
        }

        Scanner c = new Scanner(f);

        while (c.hasNext())
        {
            String teamA = c.next();
            int aScore = 0;
            String teamB = c.next();
            int bScore = 0;
            int primaryScore = 0; //updates the score of the current playing team; set to 0 when teams switch
            int primary = 0; // determines which team receives primaryScore
                while (c.hasNextInt())
                {
                    int currentNum = c.nextInt();
                    if (currentNum != 0) primaryScore =+ currentNum;
                    if (currentNum == 0){
                        if (primary%2 == 0) aScore += primaryScore;
                        else bScore += primaryScore;
                        primary++;
                        primaryScore = 0;
                    }
                }
            if (aScore > bScore) {
                teamsArray[teamIndex(teamA, teamsArray)].addWins();
            }
            if (bScore > aScore) {
                teamsArray[teamIndex(teamB, teamsArray)].addWins();
            }
        }

        System.out.println(x);
        System.out.println(Arrays.toString(teamsArray));
        System.out.println(numTeams);
    }

    public static int teamIndex(String given, Teams[] array){
        for (int i = 0; i < array.length; i++){
            if (array[i] != null && array[i].getTeamName().equals(given)) return i;
        }
        return 0;
    }
}
