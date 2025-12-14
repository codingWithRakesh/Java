package Polymorphisam;

public class polymorphisam {
    public static void main(String[] argv){
        Parent p = new Child();
        // p.childPrint();  this not accable because it inside child class
        p.print();
    }
}

class Parent {
    int age = 22;
    public void print(){
        System.out.println("Hello World");
    }
    public void print(String data){
        System.out.println(data);
    }
}

class Child extends Parent {
    public void print(){
        System.out.println("Print from child");
    }

    public void childPrint(){
        System.out.println("Child print");
    }
}