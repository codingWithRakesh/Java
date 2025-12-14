public class ConstructorOfJava {
    public static void main(String[] arg){
        Complex c = new Complex(8);
        Complex c2 = new Complex(9,8);
        c.print();
        c2.print();
    }
}

class Complex {
    int a,b;
    Complex(){
        System.out.println("Just checking..");
    }
    Complex(int fir){
        a = fir;
        b = 2;
    }
    Complex(int fir, int sec){
        a = fir;
        b = sec;
    }

    void print(){
        System.out.println(a+" + "+b+"i");
    }
}