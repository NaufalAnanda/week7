public class Manager extends Employ{

    public Manager(String name, double salary){
        super(name, salary);
    }

    @Override
    public double calculateBonus(){
        return salary * 0.5;
    }

    @Override
    public void info() {
        System.out.println("=== Data Manager ===");
        super.info();
        System.out.println("Bonus: " + calculateBonus());
    }
}