package array;

public class Main2 {

    public static void main(String[] args) {
        SingleDimensionalArray sda = new SingleDimensionalArray(10);
        sda.insert(0, 10);
        sda.insert(1, 10);
        sda.insert(2, 20);
        sda.insert(1, 30);
        sda.insert(12, 120);

        var firstElement = sda.arr[0];
        System.out.println(firstElement);
    }
}
