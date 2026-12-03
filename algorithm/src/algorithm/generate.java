package algorithm;

import java.util.Random;

public class generate {
	int[] arr;
	public static int[] generateRandomArray(int n) 
	{ Random randomGenerator = new Random();
	int[] arr = new int[n]; 
	for(int i=0;i<n;i++)
	{ 
		arr[i] = randomGenerator.nextInt();
		} 
	return arr;
	} 
	
	public static int[] generateAlreadySortedArray(int n) 
	{ 
		int[] arr = new int[n];
		for(int i=0;i<n;i++) 
		{ arr[i] = i; }
		return arr; } 
	
	public static int[] generateReverseSortedArray(int n)
	{ int[] arr = new int[n]; 
	int tmp = n; 
	for(int i=0;i<n;i++){ 
		arr[i] = tmp--;
		} 
	return arr;
		}
}

