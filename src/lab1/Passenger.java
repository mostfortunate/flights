package lab1;

/**
 *
 * @author asaadahmed
 */
public abstract class Passenger {
    public String name;
    public int age;
    
    public Passenger(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public abstract double applyDiscount(double p);
    
    public String getName() { return this.name; };
    public int getAge() { return this.age; };
    
    public void setName(String name) {
        this.name = name;
    };
    
    public void setAge(int age) {
        this.age = age;
    };
    
    public String toString() {
        return this.name;
    }
}
