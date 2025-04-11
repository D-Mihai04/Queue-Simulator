package Model;

public class Client {
    int id;
    int arrivalTime;
    int serviceTime;



    public Client(int id) {
        this.id = id;
        this.serviceTime = 0;
        this.arrivalTime = 0;
    }

    public void createRandomClient(int minArrivalTime, int maxArrivalTime, int minServiceTime, int maxServiceTime) {
        this.arrivalTime = minArrivalTime + (int) (Math.random() * (maxArrivalTime - minArrivalTime + 1));
        this.serviceTime = minServiceTime + (int) (Math.random() * (maxServiceTime - minServiceTime + 1));
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getServiceTime() {
        return serviceTime;
    }

    public void setServiceTime(int serviceTime) {
        this.serviceTime = serviceTime;
    }
}
