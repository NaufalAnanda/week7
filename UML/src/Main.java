public class Main {
    public static void main(String[] args){
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        System.out.println("Name: " + dog.getName());
        System.out.println("Age: " + dog.getAge());
        System.out.println("Breed: " + dog.getBreed());
        dog.makeSound();
    }
}
