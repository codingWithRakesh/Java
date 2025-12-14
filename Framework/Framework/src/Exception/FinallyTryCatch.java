package Exception;

public class FinallyTryCatch {
    public static void main(String[] args){
        int[] arr = new int[5];

        try{
            int result = 5/0;
            System.out.println(arr[9]);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("End");
        }
    }
}
