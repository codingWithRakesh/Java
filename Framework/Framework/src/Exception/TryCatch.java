package Exception;

public class TryCatch {
    public static void main(String[] args){
        int[] a = new int[5];

        try {
            int result = 5/0;
            System.out.println(a[8]);

        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }


        try {
            int result = 5/0;
            System.out.println(a[9]);
        } catch (ArrayIndexOutOfBoundsException | ArithmeticException | NullPointerException e){
            System.out.println(e.getMessage());
        } catch (RuntimeException r){
            System.out.println(r.getMessage());
        }

        //best practise
        try {
            int result = 4/0;
            System.out.println(a[11]);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println("working..");
    }
}

