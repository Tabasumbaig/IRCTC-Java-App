public class Ticket{    // main class
        private int ticketID;
        private User user;
        private Train train;
        private int seatBooked;
        private static int counter=1001;

        public Ticket( User user, int seatBooked, Train train){
            this.ticketID=counter++;
            this.user=user;
            this.train=train;
            this.seatBooked=seatBooked;
        }
        public int getTicketID(){
            return ticketID;
        }
        public void setTicketID(int ticketID){
            this.ticketID=ticketID;
        }
        public User getUser(){
            return user;
        }
        public void setUser(User user){
            this.user=user;
        }
        public int getSeatBooked(){
            return seatBooked;
        }
        public void setSeatBooked(int seatBooked){
            this.seatBooked=seatBooked;
        }
        public Train getTrain(){
            return train;
        }
        public void setTrain( Train train){
            this.train=train;
        }
        public int getCounter(){
            return counter;
        }
        public void setCounter(int counter){
            this.counter=counter;
        }
        @Override
        public String toString(){
            return "TicketID:" +ticketID+ "| train: "+train.getName()+ "| Route: "+ train.getSource()+"-> destination: " +train.getDestination()+
            "seates: "+seatBooked+ " | Booked By :" + user.getFullName();
        }
}