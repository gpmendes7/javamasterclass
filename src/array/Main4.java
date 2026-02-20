package array;

public class Main4 {

    public static void main(String[] args) {
        SingleDimensionalArray sda = new SingleDimensionalArray(10);
        sda.insert(0, 0);
        sda.insert(1, 20);
        sda.insert(2, 30);

        sda.searchInArray(0);
        //sda.searchInArray(20);
        //sda.searchInArray(40);

        sda.deleteValue(0);
        System.out.println(sda.arr[0]);
    }
}
