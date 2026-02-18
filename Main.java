import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Organization org = new Organization();

        ArrayList<Record> loaded =
            FileManager.loadRecords();

        for(Record r : loaded) {
            org.addRecord(r);
        }

        while(true) {

            System.out.println("\nStudent Organization Growth Tracker");
            System.out.println("1. Add Record");
            System.out.println("2. View Records");
            System.out.println("3. View Total Funds");
            System.out.println("4. View Total Engagement");
            System.out.println("5. Save and Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {

                System.out.print("Sponsor Name: ");
                String name = sc.nextLine();

                System.out.print("Amount: ");
                int amount = sc.nextInt();

                System.out.print("Engagement: ");
                int engagement = sc.nextInt();

                Record r =
                    new Record(name, amount, engagement);

                org.addRecord(r);

            }

            else if(choice == 2) {

                org.showRecords();

            }

            else if(choice == 3) {

                System.out.println(
                    "Total Funds: ₹" +
                    org.totalFunds()
                );

            }

            else if(choice == 4) {

                System.out.println(
                    "Total Engagement: " +
                    org.totalEngagement()
                );

            }

            else if(choice == 5) {

                FileManager.saveRecords(
                    org.getRecords()
                );

                break;
            }

        }

        sc.close();

    }

}
