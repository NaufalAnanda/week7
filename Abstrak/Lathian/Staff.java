public class Staff extends Employ{

    public Staff(String name, double salary){
        super(name, salary);
    }


    @Override
    public void info() {
        System.out.println("=== Data Staff ===");
        super.info();
        System.out.println("Bonus: " + calculateBonus());
    }

    @Override
    public double calculateBonus(){
        return salary * 0.3;
    }
    
}
