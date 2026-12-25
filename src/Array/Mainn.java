package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Mainn {

    public static void main(String[] args) {
        Arrayss arr= new Arrayss();
        int []numbers={7,2,3,12,6,7,1};
        arr.shift_left_delete(numbers,1);
        arr.traversal(numbers);

    }
}