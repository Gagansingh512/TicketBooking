package com.railway.service;

import java.sql.*;
import com.railway.model.Passenger;
import com.railway.repository.*;
import UI.ConsoleUI;

public class BookingService {

    public void book(Passenger p, int trainId, String cls, Date date) {

        try (Connection con = DBUtil.getConnection()) {

            con.setAutoCommit(false);

            PassengerRepository pr = new PassengerRepository();
            TrainRepository tr = new TrainRepository();
            TicketRepository tk = new TicketRepository();

            int pid = pr.save(con, p);
            int seats = tr.getSeats(con, trainId, cls);

            if (seats <= 0) {
                throw new RuntimeException("No seats available");
            }

            tr.reduceSeat(con, trainId, cls);
            int pnr = tk.createTicket(con, pid, trainId, cls, "CONFIRMED", date);


            con.commit();
            ConsoleUI.printTicket(
            	    pnr,
            	    p.name,
            	    p.age,
            	    p.gender,
            	    trainId,
            	    cls,
            	    date.toString(),
            	    "CONFIRMED"
            	);


        } catch (Exception e) {
            System.out.println("❌ Booking Failed");
        }
    }
}
