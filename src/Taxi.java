import java.util.*;

class Taxi{
     int id;
     char currentpoint='A';
     int earning=0;
    List<Booking> bookinglist=new ArrayList<>();

    public   Taxi(int id){
        this.id=id;
    }

    public boolean isTaxiAvailable(int time){
        if(bookinglist.isEmpty()){
            return true;
        }
        Booking lastbooking=bookinglist.get((bookinglist.size()-1));
        return lastbooking.dropTime<=time;
    }
    public int calculateEarning(char from,char to){
        int distance=Math.abs(from-to)*15;
        return 100+Math.max(0,(distance-5)*10);
    }
    public void addBooking(Booking booking){
        bookinglist.add(booking);
        earning+=booking.amount;
        currentpoint=booking.to;
    }
}