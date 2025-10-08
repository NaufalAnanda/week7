public abstract class Employ {
    protected String name;
    protected double salary;

    public Employ(){
        
    }

    public Employ(String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    public String getName(){
        return name;
    }

    public double getSalary(){
        return salary;
    }

    public void info(){
        System.out.println("Nama " + name);
        System.out.println("Gaji " + salary);
    }

    public abstract double calculateBonus();
}