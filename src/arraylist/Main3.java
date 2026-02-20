package arraylist;

import java.util.ArrayList;

public class Main3 {

    public static void main(String[] args) {
        ArrayList<String> stringList = new ArrayList<String>();
        stringList.add("A");
        stringList.add("B");
        stringList.add("C");
        stringList.add("D");
        stringList.add("E");
        /*for(int i=0; i<stringList.size(); i++) {
            String letter = stringList.get(i);
            System.out.println(letter);
        }*/
        for(String letter: stringList) {
            if(letter.equals("F")) {
                System.out.println("The element is found");
            }
        }

        // indexOf
        int index = stringList.indexOf("F");
        System.out.println("The element is found at index: " + index);
    }

}
