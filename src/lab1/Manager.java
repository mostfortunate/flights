package lab1;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author asaadahmed
 */
public class Manager {
    public ArrayList<Flight> flights = new ArrayList();
    public ArrayList<Ticket> tickets = new ArrayList();
    
    public Manager() {}
    
    public void createFlights() {
        int numFlights;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of flights you want to create: ");
        numFlights = scanner.nextInt();
                        
        for (int i = 0; i < numFlights; i++) {
            int flightNum, capacity;
            String origin, destination, departureTime;
            double originalPrice;
            
            System.out.print("Flight number: ");
            flightNum = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Origin: ");
            origin = scanner.nextLine().trim();

            System.out.print("Destination: ");
            destination = scanner.nextLine().trim();

            System.out.print("Departure time: ");
            departureTime = scanner.nextLine();

            System.out.print("Capacity: ");
            capacity = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Original price: ");
            originalPrice = scanner.nextDouble();            
            
            try {
                Flight f = new Flight(flightNum, origin, destination, departureTime, capacity, originalPrice);
                this.flights.add(f);
                System.out.println("Flight created successfully.");
            } catch (Exception e) {
                System.out.println("Error creating flight: " + e);
                i--;
            }
        }
    };
    
    public void displayAvailableFlights(String origin, String destination) {
        for (Flight flight : this.flights) {
            if (!flight.origin.toLowerCase().equals(origin.toLowerCase())) {
                continue;
            };
            
            if (!flight.destination.toLowerCase().equals(destination.toLowerCase())) {
                continue;
            };
            
            if (flight.capacity <= 0) {
                continue;
            };
            
            System.out.println(String.format("Displaying available flights from %s to %s:\n%s", origin, destination, flight.toString()));
        }
    };
    
    public Flight getFlight(int flightNumber) {
        for (Flight flight : this.flights) {
            if (flight.number == flightNumber) {
                return flight;
            };
        }
        return null;
    };
    
    public void bookSeat(int flightNumber, Passenger p) {
      Flight flight = getFlight(flightNumber);
      
      if (flight == null) {
          return;
      };
      
      if (!flight.bookASeat()) {
          return;
      };
      
      double price = p.applyDiscount(flight.originalPrice);
      Ticket ticket = new Ticket(p, flight, price);
      
      this.tickets.add(ticket);
      if (p instanceof Member) {
          System.out.println(String.format("Booked a ticket for a member: %s", ticket.toString()));          
      } else {
          System.out.println(String.format("Booked a ticket for a non-member: %s", ticket.toString()));                    
      }
    };
    
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.createFlights();
        manager.displayAvailableFlights("Toronto", "Kolkata");
        
        Passenger member = new Member("John Doe", 30, 6);
        Passenger nonMember = new NonMember("Jane Smith", 70);
        
        manager.bookSeat(1030, member);
        manager.bookSeat(1030, nonMember);
        
        /*
        Below is some sample input for 2 flights, along with the corresponding output.
        */
        
        /* SAMPLE INPUT        
        Enter flight number: 1030
        Enter origin: Toronto
        Enter destination: Kolkata
        Enter departure time: 03/02/99 7:50 pm
        Enter capacity: 100
        Enter original price: 1000        

        Enter flight number: 1040
        Enter origin: Toronto
        Enter destination: New York
        Enter departure time: 03/03/99 8:00 am
        Enter capacity: 50
        Enter original price: 500        
        */
        
        /* EXPECTED OUTPUT
        Flight created successfully.
        Flight created successfully.

        Displaying available flights from Toronto to Kolkata:
        Flight 1030, Toronto to Kolkata, 03/02/99 7:50 pm, original price: $1000.00
        
        Booked a ticket for a member: John Doe, Flight 1030, Toronto to Kolkata, 03/02/99 7:50 pm, original price: $1000.00, ticket price: $500.00
        Booking a ticket for a non-member: Jane Smith, Flight 1030, Toronto to Kolkata, 03/02/99 7:50 pm, original price: $1000.00, ticket price: $900.00
        */
    };
}