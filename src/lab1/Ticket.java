package lab1;

/**
 *
 * @author asaadahmed
 */
public class Ticket {
    static int numberCounter = 0;
    Passenger passenger;
    Flight flight;
    double price;
    int number;

    public Ticket(Passenger p, Flight flight, double price) {
        this.passenger = p;
        this.flight = flight;
        this.number = ++numberCounter;
        this.price = price;
    }
    
    public Passenger getPassenger() { return this.passenger; };
    public int getNumber() { return this.number; };
    public double getPrice() { return this.price; };
    public Flight getFlight() { return this.flight; };
    
    public void setPassenger(Passenger p) {
        this.passenger = p;
    };
    
    public void setNumber(int n) {
      this.number = n;  
    };
    
    public void setPrice(double price) {
        this.price = price;
    };
    
    public void setFlight(Flight f) {
      this.flight = f;  
    };
    
    public String toString() {
        return String.format("%s, %s, ticket price: $%.2f", this.passenger.toString(), this.flight.toString(), this.price);
    };
}
