public class Booking {
    int bookingid,customerid,pickiupTime,dropTime,amount;
    char from ,to;

    public Booking(int amount, int bookingid, int customerid, int dropTime, char from, int pickiupTime, char to) {
        this.amount = amount;
        this.bookingid = bookingid;
        this.customerid = customerid;
        this.dropTime = dropTime;
        this.from = from;
        this.pickiupTime = pickiupTime;
        this.to = to;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "amount=" + amount +
                ", bookingid=" + bookingid +
                ", customerid=" + customerid +
                ", pickiupTime=" + pickiupTime +
                ", dropTime=" + dropTime +
                ", from=" + from +
                ", to=" + to +
                '}';
    }
}
