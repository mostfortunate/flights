package lab1;

/**
 *
 * @author asaadahmed
 */
public class Flight {
    int number, capacity, numberOfSeatsLeft;
    String origin, destination, departureTime;
    double originalPrice;
    
    public Flight(int number, String origin, String destination, String departureTime, int capacity, double originalPrice) {
        if (destination.equals(origin)) {
            throw new IllegalArgumentException("The destination cannot be the same as the origin.");
        }
        
        this.number = number;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.capacity = capacity;
        this.numberOfSeatsLeft = capacity;
        this.originalPrice = originalPrice;
    }
    
    public int getNumber() { return this.number; };
    public String getOrigin() { return this.origin; };
    public String getDestination() { return this.destination; };
    public String getDepartureTime() { return this.departureTime; };
    public int getCapacity() { return this.capacity; };
    public int getNumberOfSeatsLeft() { return this.numberOfSeatsLeft; };
    public double getOriginalPrice() { return this.originalPrice; };
    
    public void setNumber(int number) {
        this.number = number;
    };
    
    public void setOrigin(String origin) {
        this.origin = origin;
    };
    
    public void setDestination(String destination) {
        this.destination = destination;
    };
    
    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    };
    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    };
    
    public void setNumberOfSeatsLeft(int numberOfSeatsLeft) {
        this.numberOfSeatsLeft = numberOfSeatsLeft;
    };
    
    public void setOriginalPrice(double price) {
        this.originalPrice = price;
    };
    
    public boolean bookASeat() {
        if (this.numberOfSeatsLeft > 0) {
            this.numberOfSeatsLeft -= 1;
            return true;
        }
        
        return false;
    }
    
    public String toString() {
        return String.format("Flight %d, %s to %s, %s, original price: $%.2f", this.number, this.origin, this.destination, this.departureTime, this.originalPrice);
    }
}