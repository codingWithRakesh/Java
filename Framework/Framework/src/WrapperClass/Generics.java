package WrapperClass;

public class Generics {
    public static void main(String[] args){
        GenericClass<String> g = new GenericClass<>();
        //g.setValueGeneric(23);
        g.setValueGeneric("32");

        System.out.println(g.getValue());

        GenericClass<Integer> i = new GenericClass<>();
        i.setValueGeneric(34);
        System.out.println(i.getValue());

        Student<Integer,String> obj = new Student<>(0001,"Rakesh");
        System.out.println(obj.id);
        System.out.println(obj.getId());
        System.out.println(obj.getName());

        printData("123");
        printData(1+1);

        printNumber(3765);
        printNumber(3765.56);
        printNumber(3765.357f);
    }

    static <E> void printData(E data){
        System.out.println(data);
    }

    static <E extends Number> void printNumber(E num){
        System.out.println(num);
    }
}

class GenericClass<T> {
    private T data;
    public void setValueGeneric(T data){
        this.data = data;
    }
    public T getValue(){
       return this.data;
    }
}

class Student<I,N extends String>{
    I id;
    N name;
    Student(I id, N name){
        this.id = id;
        this.name = name;
    }
    I getId(){
        return this.id;
    }
    N getName(){
        return this.name;
    }
}