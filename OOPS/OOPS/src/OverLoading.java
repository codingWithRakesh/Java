public class OverLoading {
    public static void main(String[] args) {
        MathOperations math = new MathOperations();
        math.add(1,5);
    }
}

class MathOperations{
    void add(){
        System.out.println(1+1);
    }
    void add(int a, int b){
        System.out.println(a+b);
    }
    void add(float a, float b){
        System.out.println(a+b);
    }
    void add(String a, String b){
        System.out.println(a+b);
    }
    void add(int[] nums){
        int sum = 0;
        for(int num: nums){
            sum += num;
        }
        System.out.println(sum);
    }
}