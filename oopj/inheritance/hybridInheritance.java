package oopj.inheritance;

public class hybridInheritance {
    public static void main(String args[]){
        Fish shark = new Fish();
        shark.eat();
        
        Human dipesh = new Human();
        dipesh.speak();

        Tuna sc= new Tuna();
        sc.deepswim();

        Peacock kk = new Peacock();
        kk.nationalbird();

        dipesh.leg=4;
        System.out.println("Legs: " + dipesh.leg);
        
    }
    
}

//parent class
class Animals{
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breathes");
    }
}

//chile class
class Fish extends Animals{
    int fins;
    void swim(){
        System.out.println("swims in water");
    }
}
class Bird extends Animals{
    
    void fly(){
        System.out.println("fly in air");
    }
}
class Mammal extends Animals{
    
    void walk(){
        System.out.println("walk in land");
    }
}
class Tuna extends Fish{
    void deepswim(){
        System.out.println("swims in deep water");
    }
}
class shark extends Fish{
    void upperswim(){
        System.out.println("swims in upper water");
    }
}
class Peacock extends Bird{
    void nationalbird(){
        System.out.println("Is National Bird");
    }
}
class Dog extends Mammal{
    void bark(){
        System.out.println("Barks");
    }
}
class Cat extends Mammal{
    void meow(){
        System.out.println("meows");
    }
}
class Human extends Mammal{
    int leg;
    void speak(){
        System.out.println("Can Speak");
    }
}