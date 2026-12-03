package algorithm;


public class testing {
public static void main(String args[]){
	int [] fiveThouseandR=generate.generateRandomArray(5000);
	int [] tenThouseandR=generate.generateRandomArray(10000);
	int [] fiftyThouseandR=generate.generateRandomArray(50000);
	int [] hunThouseandR=generate.generateRandomArray(100000);
	int [] fiveHunThouseandR=generate.generateRandomArray(500000);
	
	//runFiveTimesMerge(fiveThouseandR, "Merge, Random, 5000");
	//runFiveTimesMerge (tenThouseandR, "Merge, Random, 10000");
	//runFiveTimesMerge(fiftyThouseandR, "Merge, Random, 50000");
	//runFiveTimesMerge(hunThouseandR, "Merge, Random, 100000");
	//runFiveTimesMerge(fiveHunThouseandR, "Merge, Random, 500000");
	
	//runFiveTimesHeap(fiveThouseandR, "heap, Random, 5000");
	//runFiveTimesHeap (tenThouseandR, "heap, Random, 10000");
	//runFiveTimesHeap(fiftyThouseandR, "heap, Random, 50000");
	//runFiveTimesHeap(hunThouseandR, "heap, Random, 100000");
	//runFiveTimesHeap(fiveHunThouseandR, "heap, Random, 500000");
	
	//runFiveTimesGnome(fiveThouseandR, "gnome, Random, 5000");
	//runFiveTimesGnome(tenThouseandR, "gnome, Random, 10000");
	//runFiveTimesGnome(fiftyThouseandR, "gnome, Random, 50000");
	//runFiveTimesGnome(hunThouseandR, "gnome, Random, 100000");
	//runFiveTimesGnome(fiveHunThouseandR, "gnome, Random, 500000");
	
	int [] fiveThouseandS=generate.generateAlreadySortedArray(5000);
	int [] tenThouseandS=generate.generateAlreadySortedArray(10000);
	int [] fiftyThouseandS=generate.generateAlreadySortedArray(50000);
	int [] hunThouseandS=generate.generateAlreadySortedArray(100000);
	int [] fiveHunThouseandS=generate.generateAlreadySortedArray(500000);
	//runFiveTimesMerge(fiveThouseandS, "Merge, sorted, 5000");
	//runFiveTimesMerge (tenThouseandS, "Merge, sorted, 10000");
    //runFiveTimesMerge(fiftyThouseandS, "Merge, sorted, 50000");
    //runFiveTimesMerge(hunThouseandS, "Merge, sorted, 100000");
	//runFiveTimesMerge(fiveHunThouseandS, "Merge, sorted, 500000");
		
	//runFiveTimesHeap(fiveThouseandS, "heap, sorted, 5000");
	//runFiveTimesHeap (tenThouseandS, "heap, sorted, 10000");
    //runFiveTimesHeap(fiftyThouseandS, "heap, sorted, 50000");
    //runFiveTimesHeap(hunThouseandS, "heap, sorted, 100000");
	//runFiveTimesHeap(fiveHunThouseandS, "heap, sorted, 500000");
		
	//runFiveTimesGnome(fiveThouseandS, "Gnome, sorted, 5000");
	//runFiveTimesGnome (tenThouseandS, "Gnome, sorted, 10000");
    //runFiveTimesGnome(fiftyThouseandS, "Gnome, sorted, 50000");
    //runFiveTimesGnome(hunThouseandS, "Gnome, sorted, 100000");
	//runFiveTimesGnome(fiveHunThouseandS, "Gnome, sorted, 500000");
	
	int [] fiveThouseandRV=generate.generateReverseSortedArray(5000);
	int [] tenThouseandRV=generate.generateReverseSortedArray(10000);
	int [] fiftyThouseandRV=generate.generateReverseSortedArray(50000);
	int [] hunThouseandRV=generate.generateReverseSortedArray(100000);
	int [] fiveHunThouseandRV=generate.generateReverseSortedArray(500000);
	
	//runFiveTimesMerge(fiveThouseandRV, "Merge, Reversed, 5000");
    //runFiveTimesMerge (tenThouseandRV, "Merge, Reversed, 10000");
	//runFiveTimesMerge(fiftyThouseandRV, "Merge, Reversed, 50000");
	//runFiveTimesMerge(hunThouseandRV, "Merge, Reversed, 100000");
    //runFiveTimesMerge(fiveHunThouseandRV, "Merge, Reversed, 500000");
			
	//runFiveTimesHeap(fiveThouseandRV, "heap, Reversed, 5000");
	//runFiveTimesHeap (tenThouseandRV, "heap, Reversed, 10000");
    //runFiveTimesHeap(fiftyThouseandRV, "heap, Reversed, 50000");
	//runFiveTimesHeap(hunThouseandRV, "heap, Reversed, 100000");
    //runFiveTimesHeap(fiveHunThouseandRV, "heap, Reversed, 500000");
			
		//runFiveTimesGnome(fiveThouseandRV, "Gnome, Reversed, 5000");
		//runFiveTimesGnome (tenThouseandRV, "Gnome, Reversed, 10000");
	    //runFiveTimesGnome(fiftyThouseandRV, "Gnome, Reversed, 50000");
	    //runFiveTimesGnome(hunThouseandRV, "Gnome, Reversed, 100000");
		//runFiveTimesGnome(fiveHunThouseandRV, "Gnome, Reversed, 500000");
	
	for (int i=0; i<5; i++) {
		
	}

}
	
	public static double efficiencyTestingMerge (int [] A){ 
		int copy[]=A.clone();
		long startTime, endTime;
		double duration; 
		startTime = System.nanoTime(); 
		Merge.mergeSort(copy, 0, copy.length - 1);
	    endTime = System.nanoTime(); 
	    duration = ((double) (endTime- startTime)); return duration;
	}    
	public static double efficiencyTestingHeap (int [] A){ 
		int copy[]=A.clone();
		long startTime, endTime;
		double duration; 
		startTime = System.nanoTime(); 
		Heap.heapSort(copy);
	    endTime = System.nanoTime(); 
	    duration = ((double) (endTime- startTime)); return duration;
	}    
	
	public static double efficiencyTestingGnome (int [] A){ 
		int copy[]=A.clone();
		long startTime, endTime;
		double duration; 
		startTime = System.nanoTime(); 
		Gnome.gnomeSort(copy, copy.length);
	    endTime = System.nanoTime(); 
	    duration = ((double) (endTime- startTime)); return duration;
	}    
	public static void runFiveTimesMerge(int[] array, String name) {
		double total=0;
		for (int i=0; i<5; i++) {
			double time= efficiencyTestingMerge(array);
			total+=time;
			System.out.println((i+1) +" : "+ name + ": "+ time / 1000000);
		}
		System.out.println("Average: " + (total / 5) / 1000000 );
	}
	public static void runFiveTimesHeap(int[] array, String name) {
		double total=0;
		for (int i=0; i<5; i++) {
			double time= efficiencyTestingHeap(array);
			total+=time;
			System.out.println((i+1) +" : "+ name + ": "+ time / 1000000);
		}
		System.out.println("Average: " + (total / 5) / 1000000 );
	}
	public static void runFiveTimesGnome(int[] array, String name) {
		double total=0;
		for (int i=0; i<5; i++) {
			double time= efficiencyTestingGnome(array);
			total+=time;
			System.out.println((i+1) +" : "+ name + ": "+ time / 1000000);
		}
		System.out.println("Average: " + (total / 5) / 1000000 );
	}

	}
