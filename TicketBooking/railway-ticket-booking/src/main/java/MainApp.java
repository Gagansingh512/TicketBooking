


import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import com.railway.model.Passenger;

import com.railway.repository.*;
import com.railway.service.*;
import UI.ConsoleUI;

public class MainApp {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        ConsoleUI.mainHeader();

        System.out.println("1. Admin Login");
        System.out.println("2. User Login");
        System.out.print("Choice: ");
        int ch = sc.nextInt();
        sc.nextLine();

        if (ch == 1) {
            System.out.print("Admin Username: ");
            String u = sc.nextLine();
            System.out.print("Admin Password: ");
            String p = sc.nextLine();

            if (new AdminRepository().login(u, p)) {
                new AdminService().adminMenu(sc);
            }
        } else {
            System.out.print("Source: ");
            String src = sc.nextLine().toUpperCase();
            System.out.print("Destination: ");
            String dest = sc.nextLine().toUpperCase();

            TrainRepository tr = new TrainRepository();
            List trains = tr.searchTrains(src, dest);
            ConsoleUI.printTrainTable(trains);

            System.out.print("Train ID: ");
            int tid = sc.nextInt();
            System.out.println("\nAvailable Classes (DB columns): sl | ac3 | ac2 | ac1");
            System.out.print("Enter Class: ");
            String cls = sc.next().toLowerCase();


            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Gender: ");
            String g = sc.nextLine();

            Passenger p = new Passenger(name, age, g);
            new BookingService().book(p, tid, cls, Date.valueOf("2026-01-20"));
        }

        sc.close();
    }
}
