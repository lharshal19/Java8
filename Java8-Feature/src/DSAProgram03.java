import java.util.Comparator;
import java.util.TreeSet;

public class DSAProgram03 {

	/*public static void main(String[] args) {
	
		TreeSet t = new TreeSet(new MyComparator());
		t.add(10);
		t.add(5);
		t.add(20);
		t.add(15);
	
		System.out.println(t); // [20, 15, 10, 5]
	
	}
	}
	
	class MyComparator implements Comparator {
	@Override
	public int compare(Object o1, Object o2) {
		return Integer.compare((Integer) o2, (Integer) o1);
	}
	}
	
	class MyComparator implements Comparator {
	@Override
	public int compare(Object o1,Object o2) {
		Integer i1 =(Integer)o1;
		Integer i2 =(Integer)o2;
		return i1.compareTo(i2);
	}
	}
	*/

	//==============================

	//===========================         

	// Bubble Sort
	/*Time Complexity: 
		• Best Case: O(n) (when the list is already sorted) 
		• Average Case: O(n²)
	
		public static void main(String[] args) {
			//int[] arr = { 5, 1, 4, 2, 8 };
			int[] arr = { 1, 3, 2 };
			bubbleSort(arr);
			for (int i : arr) {
				System.out.print(i + " ");
			}
		}
	
		public static void bubbleSort(int[] arr) {
	
			int length = arr.length;
			boolean alreadySorted;
			for (int i = 0; i < length - 1; i++) {
				alreadySorted = false;
				for (int j = 0; j < length - i - 1; j++) {
					if (arr[j] > arr[j + 1]) {
						int temp = arr[j];
						arr[j] = arr[j + 1];
						arr[j + 1] = temp;
						alreadySorted = true;
					}
				}
				if (!alreadySorted)
					break;
			}
		}
		
	*/

	//==========================
	/*
	public static void main(String[] args) {
		int[] arr = { 38, 27, 43, 3, 9, 82, 10 };
		mergeSort(arr, 0, arr.length - 1);
		for (int num : arr) {
			System.out.print(num + " ");
		}
	}
	
	public static void mergeSort(int[] arr, int left, int right) {
		if (left < right) {
			int mid = left + (right - left) / 2;
			mergeSort(arr, left, mid);
			mergeSort(arr, mid + 1, right);
	
			merge(arr, left, mid, right);
		}
	}
	
	private static void merge(int[] arr, int left, int mid, int right) {
		int n1 = mid - left + 1;
		int n2 = right - mid;
		int[] L = new int[n1];
		int[] R = new int[n2];
		System.arraycopy(arr, left, L, 0, n1);
		System.arraycopy(arr, mid + 1, R, 0, n2);
	
		int i = 0, j = 0, k = left;
		while (i < n1 && j < n2) {
			if (L[i] <= R[j]) {
				arr[k++] = L[i++];
			} else {
				arr[k++] = R[j++];
			}
		}
	
		while (i < n1)
			arr[k++] = L[i++];
		while (j < n2)
			arr[k++] = R[j++];
	}
	*/

}

// Bubble Sort
//	Binary Search
//	Merged Sort
//
//
//
//
//
