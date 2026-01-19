package com.railway.service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.*;
import com.railway.repository.*;
import com.railway.model.Train;
import UI.ConsoleUI;

public class AdminService {

    public void adminMenu(Scanner sc) throws Exception {

        TrainRepository repo = new TrainRepository();

        while (true) {
            ConsoleUI.adminMenu();
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1: // VIEW
                    List<Train> trains = repo.getAllTrains();
                    ConsoleUI.printTrainTable(trains);
                    break;

                case 2: // ADD
                    System.out.print("Train ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Train Name: ");
                    String name = sc.nextLine();

                    System.out.print("Source: ");
                    String src = sc.nextLine().toUpperCase();

                    System.out.print("Destination: ");
                    String dest = sc.nextLine().toUpperCase();

                    System.out.print("SL seats: ");
                    int sl = sc.nextInt();
                    System.out.print("3AC seats: ");
                    int ac3 = sc.nextInt();
                    System.out.print("2AC seats: ");
                    int ac2 = sc.nextInt();
                    System.out.print("1AC seats: ");
                    int ac1 = sc.nextInt();

                    repo.addTrain(id, name, src, dest, sl, ac3, ac2, ac1);
                    ConsoleUI.success("Train added successfully");
                    break;

                case 3: // DELETE
                    System.out.print("Enter Train ID to delete: ");
                    int delId = sc.nextInt();
                    repo.deleteTrain(delId);
                    ConsoleUI.success("Train deleted successfully");
                    break;

                case 4: // UPDATE
                    System.out.print("Train ID to update: ");
                    int upId = sc.nextInt();

                    System.out.print("New SL seats: ");
                    int nsl = sc.nextInt();
                    System.out.print("New 3AC seats: ");
                    int nac3 = sc.nextInt();
                    System.out.print("New 2AC seats: ");
                    int nac2 = sc.nextInt();
                    System.out.print("New 1AC seats: ");
                    int nac1 = sc.nextInt();

                    repo.updateSeats(upId, nsl, nac3, nac2, nac1);
                    ConsoleUI.success("Train updated successfully");
                    break;
                    
                case 5: // VIEW ALL TICKETS
                    Connection con = DBUtil.getConnection();
                    ResultSet rs = new TicketRepository().getAllTickets(con);
                    ConsoleUI.printAllTickets(rs);
                    con.close();
                    break;

                case 6:
                    ConsoleUI.success("Admin Logged out");
                    return;


                default:
                    ConsoleUI.error("Invalid choice");
            }
        }
    }
}
