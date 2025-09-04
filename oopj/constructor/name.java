package oopj.constructor;

public class name {
    public static void main(String args[]){
       Student s1 = new Student();
       Student s2 = new Student("Dipesh shah");
       Student s3 = new Student(123); 
    }
}

class Student{
    String name;
    int roll;
    
    Student(){
       System.out.println("Dipesh shah");
    }

    Student(String name){
        this.name=name;
    }

    Student(int roll){
        this.roll=roll;
    }
    
}
