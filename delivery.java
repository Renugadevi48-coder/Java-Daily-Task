class Parcel {
    //private int trackId;
    private String centralName;
    private String receiverName;
    private int weight;
    private int rate;
    private String deliverystatus;

    private static int deliverystatuscount = 0;

    public Parcel(String centralName, String receiverName, int weight, int rate, String deliverystatus) {
        this.centralName = centralName;
        this.receiverName = receiverName;
        this.weight = weight;
        this.rate = rate;
        this.deliverystatus = deliverystatus;
        Parcel.deliverystatuscount++;
    }

    public int calculateDeliveryCost() {
        return weight * rate;
    }


    void displayDetails() {
        System.out.println("Central Name: " + centralName);
        System.out.println("Receiver Name: " + receiverName);
        System.out.println("Weight: " + weight);
        System.out.println("Rate: " + rate);
        System.out.println("Delivery Status: " + deliverystatus);
        System.out.println("Total Delivery Cost: " + calculateDeliveryCost());
    }

    void displaydeliverystatus() {
        System.out.println("Total Deliveries: " + deliverystatuscount);
    }
}

    public class Constructor {
    public static void main(String[] args) {
        Parcel parcel1 = new Parcel("Central 1", "Receiver 1", 10, 5, "In Transit");
        parcel1.displayDetails();
        parcel1.displaydeliverystatus();
    }
}