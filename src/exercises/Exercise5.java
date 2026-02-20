package exercises;

import java.util.Arrays;

public class Exercise5 {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 1, 4, 2, 2, 5, 6,7, 5, 5};
        int[] newArray = removeDuplicates(array);
        System.out.println(Arrays.toString(newArray));
    }

    public static int[] removeDuplicates(int[] array){
        int n = array.length;
        int[] uniqueArray = new int[n];
        int index = 0;

        for(int i = 0; i < n; i++){
            boolean isDuplicate = false;
            for(int j = i + 1; j < n; j++){
                if(array[i] == array[j]){
                    isDuplicate = true;
                    break;
                }
            }
            if(!isDuplicate) {
                uniqueArray[index++] = array[i];
            }
        }

        return Arrays.copyOf(uniqueArray,index);
    }

}
