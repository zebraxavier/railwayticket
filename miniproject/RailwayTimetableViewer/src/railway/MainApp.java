package railway;

import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Admin\n2. User\n3. Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("1. Add Train\n2. Delete Train");
                int adminChoice = sc.nextInt();

                if (adminChoice == 1)
                    AdminModule.addTrain();
                else {
                    System.out.print("Train Number: ");
                    AdminModule.deleteTrain(sc.nextInt());
                }
            }

            else if (choice == 2) {
                System.out.println("1. List Trains\n2. Search by Train No\n3. Search by Station");
                int userChoice = sc.nextInt();

                if (userChoice == 1)
                    UserModule.listAllTrains();
                else if (userChoice == 2) {
                    System.out.print("Enter Train No: ");
                    UserModule.searchByTrainNumber(sc.nextInt());
                } else {
                    sc.nextLine();
                    System.out.print("Enter Station: ");
                    UserModule.searchByStation(sc.nextLine());
                }
            }

            else break;
        }
    }
}
