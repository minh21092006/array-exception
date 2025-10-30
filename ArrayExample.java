package exception.array_example;

import java.util.Random;
import java.util.Scanner;

public class ArrayExample {
    public Integer[] createRandom(){
        Random rd = new Random();
        Integer[] arr = new Integer[100];
        System.out.println("Lists of elements in array: ");
        for(int i=0;i<100;i++){
            arr[i]= rd.nextInt(100);
            System.out.print(arr[i]+" ");
        }
        return arr;
    }

    public static void main(String[] args) {
        ArrayExample arrExample = new ArrayExample();
        Integer[] arr = arrExample.createRandom();
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nEnter an index of a random element: ");
        int x= scanner.nextInt();
        try {
            System.out.println("Value of element at index "+x+": "+arr[x]);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Index is out of array limit.");
        }
    }
}
