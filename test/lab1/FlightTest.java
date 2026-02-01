package lab1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author asaadahmed
 */
public class FlightTest {
    
    public FlightTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of the constructor of class Flight with valid arguments.
     */
    @Test
    public void testConstructor() {
     Flight validFlight = new Flight(1030, "Toronto", "Kolkata", "03/02/99 7:50 pm", 200, 1000.0);
     assertNotNull(validFlight);
    }
    
    /**
     * Test of the constructor of class Flight with invalid arguments.
     */
    @Test
    public void testInvalidConstructor() {
     assertThrows(IllegalArgumentException.class, () -> {
         new Flight(1030, "Toronto", "Toronto", "03/02/99 7:50 pm", 200, 1000.0);
     });
    }
    
    /**
     * Test of bookASeat method, of class Flight, to test valid booking.
     */
    @Test
    public void testValidBookASeat() {
        Flight flight = new Flight(1030, "Toronto", "Seattle", "01/15/2025 12:00 pm", 10, 1000.0);
        assertTrue(flight.bookASeat());
    }
    
    /**
     * Test of bookASeat method, of class Flight, to test overbooking.
     */
    @Test
    public void testInvalidBookASeat() {
        Flight flight = new Flight(1030, "Toronto", "Seattle", "01/15/2025 12:00 pm", 0, 1000.0);
        assertFalse(flight.bookASeat());
    }

    /**
     * Test of toString method, of class Flight.
     */
    @Test
    public void testToString() {        
        Flight flight = new Flight(1030, "Toronto", "Kolkata", "03/02/99 7:50 pm", 200, 1000.0);
        assertEquals(flight.toString(), "Flight 1030, Toronto to Kolkata, 03/02/99 7:50 pm, original price: $1000.00");
    }
    
    /**
     * Tests each getter and setter. First we use set, then we test get and expect the value we set..
     */
    @Test
    public void testGetterSetter() {
        Flight flight = new Flight(1030, "Toronto", "Kolkata", "03/02/99 7:50 pm", 200, 1000.0);

        // Test flight number
        flight.setNumber(2020);
        assertEquals(2020, flight.getNumber());

        // Test origin
        flight.setOrigin("Vancouver");
        assertEquals("Vancouver", flight.getOrigin());

        // Test destination
        flight.setDestination("Delhi");
        assertEquals("Delhi", flight.getDestination());

        // Test departure time
        flight.setDepartureTime("04/15/99 9:30 am");
        assertEquals("04/15/99 9:30 am", flight.getDepartureTime());

        // Test capacity
        flight.setCapacity(300);
        assertEquals(300, flight.getCapacity());

        // Test number of seats left
        flight.setNumberOfSeatsLeft(150);
        assertEquals(150, flight.getNumberOfSeatsLeft());

        // Test original price
        flight.setOriginalPrice(1200.0);
        assertEquals(1200.0, flight.getOriginalPrice());
    }   
}
