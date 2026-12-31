import java.util.Arrays;
import java.util.Scanner;

public class SelectionSort {

    public static int[] selectionSort(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[min] > arr[j]) {
                    min = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;

        }
        return arr;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of an array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter elements into the array: ");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Array before selection sort: " + Arrays.toString(arr));
        System.out.println("Array after selection sort: " + Arrays.toString(selectionSort(arr)));

        sc.close();

    }
}
