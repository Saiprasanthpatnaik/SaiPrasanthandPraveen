package p1;

public class SortArray {

	 public static void main(String[] args) {
		
		 int []arr= {13,2,14,11,10,17};
		 int n=arr.length;
		 int temp=0;
		 for(int i=0;i<n;i++) {
			 
			 for(int j=i+1;j<n;j++) {
				  
				 if(arr[i]>arr[j]) {
					 temp=arr[i];
					 arr[i]=arr[j];
					 arr[j]=temp;
					 
				 }
				 
				 
			 }
		 }
		 
		 
		 for(int ele:arr) {
			 System.out.print(" ");
			 System.out.print(ele);
		 }
		 
	}
}
