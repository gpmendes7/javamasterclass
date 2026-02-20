package arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class Main4 {

    public static void main(String[] args) {
        ArrayList<String> stringList = new ArrayList<String>(Arrays.asList("A", "B", "C", "D", "E"));
        stringList.remove("D");
        System.out.println(stringList);
    }

}
