import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingServices {
    private List<Train> trainList = new ArrayList<>();
    private List<Ticket> ticketList = new ArrayList<>();

    public BookingServices() {
        trainList.add(new Train(101, "Rajdhani Express", "Delhi", "Mumbai", 67));
        trainList.add(new Train(1002, "Rajdhani Express", "Mumbai", "Mumbai", 67));
        trainList.add(new Train(1003, "Rajdhani Express", "Nanded", "Mumbai", 67));
        trainList.add(new Train(1004, "Rajdhani Express", "Parbhani", "Mumbai", 67));
        trainList.add(new Train(1005, "Rajdhani Express", "Delhi", "Mumbai", 67));
        trainList.add(new Train(1006, "Rajdhani Express", "Delhi", "Mumbai", 67));
        trainList.add(new Train(1007, "Rajdhani Express", "Delhi", "Mumbai", 67));
    }

    public List<Train> searchTrain(String source, String destination) {
        List<Train> res = new ArrayList<>();
        for (Train train : trainList) {
            if (train.getSource().equalsIgnoreCase(source) &&
                train.getDestination().equalsIgnoreCase(destination)) {
                res.add(train);
            }
        }
        return res;
    }

    public Ticket bookTicket(User user, int trainID, int seatCount) {
        for (Train train : trainList) {
            if (train.getTrainID() == trainID) {
                if (train.bookSeates(seatCount)) {
                    Ticket ticket = new Ticket(user, seatCount, train);
                    ticketList.add(ticket);
                    return ticket;
                } else {
                    System.out.println("Not enough seats available");
                    return null;
                }
            }
        }
        System.out.println("Train ID not found");
        return null;
    }

    public List<Ticket> getTicketByUser(User user) {
        List<Ticket> res = new ArrayList<>();
        for (Ticket ticket : ticketList) {
            if (ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername())) {
                res.add(ticket);
            }
        }
        return res;
    }

    public boolean cancleTicket(int ticketID, User user) {
        Iterator<Ticket> iterator = ticketList.iterator();
        while (iterator.hasNext()) {
            Ticket ticket = iterator.next();
            if (ticket.getTicketID() == ticketID &&
                ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername())) {
                Train train = ticket.getTrain();
                train.cancleSeates(ticket.getSeatBooked()); // make sure this method exists
                iterator.remove();
                System.out.println("Ticket " + ticketID + " cancelled successfully");
                return true;
            }
        }
        System.out.println("Your ticket not found in list");
        return false;
    }

    public void listAllTrains() {
        System.out.println("List of all trains...");
        for (Train train : trainList) {
            System.out.println(train);
        }
    }
}
