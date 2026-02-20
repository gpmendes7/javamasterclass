package bigo;

public class Main2 {

    public static int pairSumSequence(int n) {
        int total = 0;
        for(int i =0; i<=n; i++) {
            total = total + pairSum(i, i+1);
        }
        return total;
    }

    public static int pairSum(int a, int b) {
        return a+b;
    }

    public static void main(String[] args) {
        System.out.println(pairSumSequence(3));
    }

}
