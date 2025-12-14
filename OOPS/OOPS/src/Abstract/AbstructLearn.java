package Abstract;

public class AbstructLearn {
    public static void main(String[] arg){
        Car car = new Car();
        car.brak();
        car.horn();

        Bick bick =  new Bick();
        bick.brak();
        bick.horn();
    }
}

abstract class Veical {
    public abstract void horn();
    public abstract void brak();
    public void print(){
        System.out.println("hello world");
    }
}

class Car extends Veical {
    public void horn(){
        System.out.println("horn");
    }
    public void brak(){
        System.out.println("breack");
    }
}

class Bick extends Veical {

    @Override
    public void horn() {
        System.out.println("Inside Bick Horn");
    }

    @Override
    public void brak() {
        System.out.println("Inside Bick Break");
    }
}