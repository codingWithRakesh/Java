public class Main {
    public static void main(String[] a){
        Dog dog = new Dog();
        dog.name = "john";
        dog.walk();

        Dog newDog = new Dog();
        newDog.name = "Don";
        newDog.shout();

        Cat cat = new Cat();
        cat.name = "mo";
        cat.meow();
    }
}

class Dog{
    String name;
    void walk(){
        System.out.println(name+" walking..");
    }
    void shout(){
        System.out.println(name+" Shouting...");
    }
}

class Cat{
    String name;
    void meow(){
        System.out.println("meow");
    }
}

class MathOperation{
    void add(){
        System.out.println(2+2);
    }
}