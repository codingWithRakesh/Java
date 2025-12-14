package FunctionInterFaces;

public class InterFacesFun {
    public static void main(String[] arg){
        Animal ani = new Animal() {
            void run(){
                System.out.println("running..");
            }
        };
        ani.walk();
        ani.run();

        Bird bird = new Bird() {
            @Override
            public void fly() {
                System.out.println("flying");
            }
        };

        Bird hen = () -> {
            System.out.println("running on the ground..");
        };
    }
}

interface Bird {
    void fly();
}

class Animal{
    void walk(){
        System.out.println("walking..");
    }

    void run(){
        System.out.println("run");
    }
}