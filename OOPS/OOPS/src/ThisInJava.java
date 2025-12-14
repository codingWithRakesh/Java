public class ThisInJava {
    public static void main(String[] args) {
        DoFullName fn = new DoFullName("Rakesh","Garai");
        fn.print();
        DoFullName fn2 = new DoFullName("Nitish","Kumar");
        DoFullName newFN = fn2.byOp(fn);
        newFN.print();
    }
}

class DoFullName {
    String firstName;
    String secondName;
    DoFullName(){
        System.out.println("Checking...");
    }
    DoFullName(String firstName, String secondName){
        this.firstName = firstName;
        this.secondName = secondName;
    }
    void print(){
        System.out.println("FullName = "+firstName+" "+secondName);
    }

    DoFullName byOp(DoFullName ll){
        this.print();
        DoFullName fn = new DoFullName(ll.firstName, ll.secondName);
        fn.print();
        return fn;
    }
}