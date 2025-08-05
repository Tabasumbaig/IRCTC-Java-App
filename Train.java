public class Train {
    private int trainID;
    private String name;
    private String source;
    private String destination;
    private int totalSeates;
    private int availableSeates;

    public Train(int trainID, String name, String source, String destination, int totalSeates) {
        this.trainID = trainID;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.totalSeates = totalSeates;
        this.availableSeates = totalSeates;
    }

    public int getTrainID() {
        return trainID;
    }

    public void setTrainID(int trainID) {
        this.trainID = trainID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getTotalSeates() {
        return totalSeates;
    }

    public void setTotalSeates(int totalSeates) {
        this.totalSeates = totalSeates;
    }

    public int getAvailableSeates() {
        return availableSeates;
    }

    public void setAvailableSeates(int availableSeates) {
        this.availableSeates = availableSeates;
    }

    public boolean bookSeates(int count) {
        if (count <= availableSeates) {
            availableSeates -= count;
            return true;
        } else {
            return false;
        }
    }

    public void cancleSeates(int count) {
        availableSeates += count;
    }

    @Override
    public String toString() {
        return trainID + " | " + source + " -> " + destination + " SeatsAvailable : " + availableSeates;
    }
}
