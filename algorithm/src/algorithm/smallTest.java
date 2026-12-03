package algorithm;

import java.util.Arrays;

public class smallTest {
public static void main(String[]args) {
	 int arr[] = {38, 27, 43, 10};
     Merge.mergeSort(arr, 0, arr.length - 1);
     int n = arr.length;
     for (int i = 0; i < n; ++i)
         System.out.print(arr[i] + " ");
     System.out.println();
     
     int[] arr2 = { 9, 4, 3, 8, 10, 2, 5 };

     Heap.heapSort(arr2);

     for (int i = 0; i < arr2.length; ++i)
         System.out.print(arr2[i] + " ");
     
     System.out.printf("\n");
     
     int arr3[] = { 34, 2, 10, -9 };

     Gnome.gnomeSort(arr3, arr3.length);

     System.out.print("Sorted sequence after applying Gnome sort: ");
     System.out.println(Arrays.toString(arr3));
}
}
