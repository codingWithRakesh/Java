package Exception;

import java.util.Scanner;

public class ThrowException {
    public static void main(String[] args){
        int[] arr = new int[4];
        //example 1
        try {
            retuenValue(arr);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        //example 2
        divideByZero(4);
        try {
            divideByZero(0);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        //example 3
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter your age : ");
        int age = sc.nextInt();
        try{
            if(age < 100){
                System.out.println("Your age is "+age);
            } else if (age > 100) {
                throw new MyException("Invalid age");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    static int retuenValue(int[] a) throws ArithmeticException {
        return a[9];
    }

    public static void divideByZero(int divi) throws ArithmeticException{
        if(divi != 0){
            System.out.println(3/divi);
        }else {
            throw new ArithmeticException("try to divide");
        }
    }

}

class MyException extends Exception {
    public MyException(String message){
        super(message);
    }
}
