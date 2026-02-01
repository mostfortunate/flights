package lab1;

/**
 *
 * @author asaadahmed
 */
public class Member extends Passenger {
    int yearsOfMembership;
    
    public Member(String name, int age, int yearsOfMembership) {
        super(name, age);
        this.yearsOfMembership = yearsOfMembership;
    };
    
    public double applyDiscount(double p) {        
        double discount = 0;
        
        if (this.yearsOfMembership > 5) {
            discount = 0.5;
        } else if (this.yearsOfMembership > 1 && this.yearsOfMembership <= 5) {
            discount = 0.1;
        };
        
        return p - (discount * p);
    };
}
