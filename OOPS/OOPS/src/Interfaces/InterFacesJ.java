package Interfaces;

public class InterFacesJ {
    public static void main(String[] ab){
        Hybrid hy = new Hybrid();
        System.out.println(Animal.version);
        System.out.println(Human.age);
        hy.education();
        hy.jobs();
        hy.walk();
    }
}

interface Animal {
    int version = 1;
    void walk();
    void speak();
    void same();
    default void check(){
        System.out.println("check");
    }
}

interface Human {
    int age = 22;
    void education();
    void jobs();
    void same();
    default void run(){
        System.out.println("Run");
    }
}

class Hybrid implements Animal,Human{

    @Override
    public void walk() {
        System.out.println("Walk");
    }

    @Override
    public void speak() {
        System.out.println("Speak");
    }

    @Override
    public void education() {
        System.out.println("Education");
    }

    @Override
    public void jobs() {
        System.out.println("Jobs");
    }

    @Override
    public void same() {
        System.out.println("Same");
    }
}