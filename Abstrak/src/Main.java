abstract class Vehicle{
    abstract void move();
    public String merk;
}

class Car extends Vehicle{
    void move(){
        System.out.println("Car is moving");
    }
}

class Boat extends Vehicle{
    void move(){
        System.out.println("Boat is sailing");
    }
}

public class Main{
    public static void main(String[] args){
        Vehicle v1 = new Car();
        Vehicle v2 = new Boat();
        v1.merk = "Toyota";
        v2.merk = "Dufour";
        
        v1.move();
        v2.move();

        System.out.println("Car merk: "+ v1.merk);
        System.out.println("Boat merk: "+ v2.merk);

    }
}



