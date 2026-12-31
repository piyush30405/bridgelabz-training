public class SecondLargest{
	public static void main(String[] args){
		int[] arr = {10,43,2,78,65,12,34};
		int largest = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++){
			if(arr[i]>largest){
				second = largest;
				largest = arr[i];
			}
			else if(arr[i]>second && arr[i]!=largest){
				second = arr[i];
			}
		}
		System.out.println("Second Largest Number in the array is:" +second);
	}
}
