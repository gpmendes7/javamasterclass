package arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<Integer>(Arrays.asList(30,10,20));
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(2,4);
        System.out.println(numbers);
        ArrayList<String> stringList = new ArrayList<String>();
        stringList.add("A");
        stringList.add("B");
        System.out.println(stringList);
    }

}
