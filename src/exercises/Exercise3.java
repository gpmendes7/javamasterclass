package exercises;

import java.util.Arrays;

public class Exercise3 {

    public static void main(String[] args) {
        int[] array = {9, 8, 3, 4, 10, 20, 1};

        int[] arrayTopTwoScores = findTopTwoScores(array);

        System.out.println(Arrays.toString(arrayTopTwoScores));
    }

    public static int[] findTopTwoScores(int[] array) {
        int firstHighest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int score : array) {
            if (score > firstHighest) {
                secondHighest = firstHighest;
                firstHighest = score;
            } else if (score > secondHighest && score < firstHighest) {
                secondHighest = score;
            }
        }

        return new int[]{firstHighest, secondHighest};

    }

}
