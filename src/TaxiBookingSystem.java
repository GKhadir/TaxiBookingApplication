import java.util.*;

public class TaxiBookingSystem {
    static List<Taxi> taxi=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);
    static int customerCount=1;
    public static void main(String[] args) {
        System.out.println("Enter number of taxi : ");
        int numTaxi=sc.nextInt();
        initalizeTaxis(numTaxi);
        while(true){
            System.out.println("\n1. Book Taxi\n2. Display Taxi Details\n3. Exit ");
            System.out.println("Enter your choice : ");
            int choice=sc.nextInt();

            switch (choice){
                case 1:
                    bookTaxi();
                    break;
                case 2:
                    displayTaxiDetails();
                    break;
                case 3:
                    System.out.println("Exiting...!");
                    return;
                default:
                    System.out.println("Wrong choice");
            }
        }
    }
    public static void initalizeTaxis(int n){
        for(int i=0;i<=n;i++){
            taxi.add(new Taxi(i));
        }
    }
    public static void bookTaxi(){
        int customerid=customerCount++;
        System.out.println("Enter pickup location (A-F): ");
        char pickup=sc.next().toUpperCase().charAt(0);
        System.out.println("Enter drop location (A-F): ");
        char drop=sc.next().toUpperCase().charAt(0);
        System.out.println("Enter pickup Time in hours: ");
        int pickuptime=sc.nextInt();

        Taxi selectedTaxi=null;
        int minDistance=Integer.MAX_VALUE;
        for(Taxi taxi:taxi){
            if(taxi.isTaxiAvailable(pickuptime)){
                int distance=Math.abs(taxi.currentpoint-pickup);
                if(distance<minDistance||(distance==minDistance&&taxi.earning<selectedTaxi.earning)){
                    selectedTaxi=taxi;
                    minDistance=distance;
                }
            }
        }
        if(selectedTaxi==null){
            System.out.println("Taxi not available");
            return;
        }
        int dropTime=pickuptime+Math.abs(drop-pickuptime);
        int amount=selectedTaxi.calculateEarning(pickup,drop);
        System.out.println("Total Earning:##################S "+amount);
        int bookingid=selectedTaxi.bookinglist.size();

        Booking booking=new Booking(amount,bookingid,customerid,dropTime,pickup,pickuptime,drop);
        selectedTaxi.addBooking(booking);
        System.out.println("Taxi-"+selectedTaxi.id+"is booked");
    }
    public static void displayTaxiDetails(){
        for(Taxi taxi:taxi){
            for(Booking booking:taxi.bookinglist){
                System.out.println("Taxi-"+taxi.id+" Total Earning: "+taxi.earning);
                System.out.println(booking.toString());
            }
        }
    }
}
