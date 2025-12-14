package NestingClass;

public class Nesting {
    class Car{
        public static int vheels = 4;
        private int gate = 0;

        public int getGate() {
            return gate;
        }

        public void setGate(int gate) {
            this.gate = gate;
        }
    }

    static class Bird {
        void fly(){
            System.out.println("fly");
        }
    }

    public static void main(String[] args) {
        Car car = new Nesting().new Car();
        car.setGate(4);
        System.out.println(car.getGate());
        Car.vheels = 34;

        Bird bird = new Nesting.Bird();
        bird.fly();
    }
}
