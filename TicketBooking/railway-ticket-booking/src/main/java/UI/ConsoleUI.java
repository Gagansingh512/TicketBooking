package UI;

import java.sql.ResultSet;
import java.util.List;

import com.railway.model.Train;

public class ConsoleUI {

    public static void mainHeader() {
        System.out.println("\n===============================================");
        System.out.println("      RAILWAY TICKET BOOKING SYSTEM");
        System.out.println("===============================================");
    }

    public static void adminMenu() {
        System.out.println("\n========== ADMIN MENU ==========");
        System.out.println("1. View All Trains");
        System.out.println("2. Add Train");
        System.out.println("3. Delete Train");
        System.out.println("4. Update Train");
        System.out.println("5. View All Tickets");
        System.out.println("6. Logout");
        System.out.print("Enter choice: ");
    }


    public static void printTrainTable(List<Train> trains) {
        System.out.println("\n==============================================================");
        System.out.printf("%-6s %-22s %-20s %-4s %-4s %-4s %-4s%n",
                "ID","TRAIN NAME","ROUTE","SL","3AC","2AC","1AC");
        System.out.println("--------------------------------------------------------------");

        for (Train t : trains) {
            System.out.printf("%-6d %-22s %-9s→%-9s %-4d %-4d %-4d %-4d%n",
                    t.id, t.name, t.source, t.destination,
                    t.sl, t.ac3, t.ac2, t.ac1);
        }
    }
    public static void success(String msg) {
        System.out.println("✅ " + msg);
    }

    public static void error(String msg) {
        System.out.println("❌ " + msg);
    }
    
    public static void printTicket(int pnr,
            String name,
            int age,
            String gender,
            int trainId,
            String cls,
            String date,
            String status) {

System.out.println("\n================================================");
System.out.println("               🎟️ TICKET DETAILS");
System.out.println("================================================");
System.out.println("PNR           : " + pnr);
System.out.println("Passenger     : " + name);
System.out.println("Age / Gender  : " + age + " / " + gender);
System.out.println("Train ID      : " + trainId);
System.out.println("Class         : " + cls);
System.out.println("Journey Date  : " + date);
System.out.println("Status        : " + status);
System.out.println("================================================");
}
    public static void printAllTickets(ResultSet rs) throws Exception {

        System.out.println("\n================ ALL PASSENGER TICKETS ================");
        System.out.printf(
            "%-6s %-10s %-5s %-8s %-8s %-6s %-10s %-12s%n",
            "PNR", "NAME", "AGE", "GENDER",
            "TRAIN", "CLASS", "STATUS", "DATE"
        );
        System.out.println("------------------------------------------------------");

        while (rs.next()) {
            System.out.printf(
                "%-6d %-10s %-5d %-8s %-8d %-6s %-10s %-12s%n",
                rs.getInt("ticket_id"),
                rs.getString("name"),
                rs.getInt("age"),
                rs.getString("gender"),
                rs.getInt("train_id"),
                rs.getString("class"),
                rs.getString("status"),
                rs.getDate("journey_date")
            );
        }
    }



}
