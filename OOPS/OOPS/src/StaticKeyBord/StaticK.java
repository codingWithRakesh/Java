package StaticKeyBord;

public class StaticK {
    static int count = 0;
    static final int version = 2;
    static {
        //do some task
    }
    int value = 0;
    public static void main(String[] arg){
//        System.out.println(value); can't
//        version = 0; can't
        count = 9;
        System.out.println(count);
    }
}
