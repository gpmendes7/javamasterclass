package exercises;

public class Exercise4 {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 6};
        System.out.println(findMissingNumberInArray(array));
    }

    public static int findMissingNumberInArray(int[] array) {
        int n = array.length+1;
        int expectedSum = (n * (n+1)) / 2;
        int actualSum = 0;

        for(int number : array) {
            actualSum += number;
        }

        return expectedSum - actualSum;
    }

}
