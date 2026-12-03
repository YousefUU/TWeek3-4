public class reverseArray{
	public static void main(String[]args){
		int [] numbers = {10,20,30,40,50};
		int [] reversed = reverseArray(numbers);
		System.out.print("[");
		for(int i = 0; i < reversed.length; i++){
			System.out.print(reversed[i]);
			if(i < reversed.length - 1){
				System.out.print(" ,");
			}

		}
		System.out.print("]");


	}
	public static int[] reverseArray(int[] arr){
		int left = 0;
		int right = arr.length - 1; 

		while(left < right){
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;

		}
		return arr;

	}	
}
