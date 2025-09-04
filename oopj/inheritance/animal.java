package oopj.inheritance;

public class animal {
    public static void main(String args[]){
        Fish shark = new Fish();
        shark.eat();
        shark.swim();
        shark.breathe();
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

