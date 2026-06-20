import java.io.File;
import java.util.Scanner;

public class RankingSummary {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(new File("babynameranking2010.txt"));

        System.out.println("Rank\tBoy Name\tGirl Name");

        for (int i = 0; i < 5; i++) {
            int rank = input.nextInt();
            String boyName = input.next();
            input.nextInt();
            String girlName = input.next();
            input.nextInt();

            System.out.println(rank + "\t" + boyName + "\t\t" + girlName);
        }

        input.close();
    }
}