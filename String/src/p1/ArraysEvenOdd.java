package p1;

import java.util.ArrayList;
import java.util.List;

public class ArraysEvenOdd {
public static void main(String[] args) {
	
	int []arr= {1,2,3,4,5,6};
	List<Integer> even = new ArrayList<Integer>();
	List<Integer> odd = new ArrayList<Integer>();
	
	for(int i=0;i<arr.length;i++) {
		
		if(arr[i]%2==0) {
			even.add(arr[i]);
		}
		else
		{
			odd.add(arr[i]);
		}
		
	}
	
	System.out.println("Even");
	for(Integer ev:even) {
		System.out.print(ev);
	}
	System.out.println("\nOdd");
	for(Integer od:odd) {
		System.out.print(od);
	}
}
}
