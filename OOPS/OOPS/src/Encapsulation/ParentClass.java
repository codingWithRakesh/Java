package Encapsulation;

public class ParentClass extends ChildClass {
    public static void main(String[] arg){
        ParentClass p = new ParentClass();
        p.setAge(23);
        int age = p.getAge();
        System.out.println(age);
    }
}
