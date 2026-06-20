import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class RankingSummary {
    public static void main(String[] args) throws FileNotFoundException {

        Scanner boyFile = new Scanner(new File("boynames.txt"));
        Scanner girlFile = new Scanner(new File("girlnames.txt"));

        System.out.println("Rank\tBoy Name\tGirl Name");

        for (int i = 1; i <= 5; i++) {
            String boyName = boyFile.nextLine();
            String girlName = girlFile.nextLine();

            System.out.println(i + "\t" + boyName + "\t\t" + girlName);
        }

        boyFile.close();
        girlFile.close();
    }
}