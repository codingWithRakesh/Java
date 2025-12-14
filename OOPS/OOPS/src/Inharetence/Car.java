package Inharetence;

public class Car extends Veical {
    private String color;
    public Car(){
        super(4);
        System.out.println("Running Car..");
    }
    public void setColor(String color){
        this.color = color;
    }
    public String getColor(){
        return this.color;
    }
    public Car(String color){
        super(4);
        this.color = color;
    }
    void printColor(){
        System.out.println(this.color);
    }
    void print(){
        System.out.println("print Car");
    }
    public static void main(String[] a){
        Car car = new Car("Red");
        car.printVh();
        car.printColor();
        car.print();
    }
}
