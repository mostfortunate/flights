package lab1;

/**
 *
 * @author asaadahmed
 */
public class NonMember extends Passenger {    
    public NonMember(String name, int age) {
        super(name, age);
    };
    
    public double applyDiscount(double p) {        
        return this.age > 65 ? p - (0.1 * p) : p;
    };
}
