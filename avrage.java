import java.util.Scanner;
public class avrage{
	
	public static void main(String[]args){
		Scanner scan = new Scanner(System.in);
		System.out.print("Whats the avrage of your input");

		int count = scan.nextInt();

		int [] numbers = new int[count];
		for (int i = 0; i < numbers.length; i++){

			System.out.print("enter your number" + (i + 1) + ":");
			numbers[i] = scan.nextInt();

		}

		double avg = calculateavrage(numbers);
		System.out.print("avg is " + avg);
		scan.close();


	}

	public static double calculateavrage(int[]arr){

		if(arr.length == 0){
			return 0.0;
		}

		double sum = 0.0;
		for(int i = 0; i < arr.length; i++){

			sum += arr[i];
		}
		return sum / arr.length;

	}

}