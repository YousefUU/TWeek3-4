public class pin{
	
	public static void main (String[]args){
		int [] pin = generatecode(6);
		System.out.print("[");
		for(int i = 0; i < pin.length; i++){
			System.out.print(pin[i]);
			if(i < pin.length - 1){
				System.out.print(", ");
			}
		}
		System.out.print("]");

	}
	public static int [] generatecode (int length){
		int [] number = new int[length];
		for(int i = 0; i < length; i++){
			int digit = (int)(Math.random()*10);
			while(i > 0 && digit == number[i-1]){
				digit = (int)(Math.random()*10);
			}
			number[i] = digit;

		}

		return number;
	}


}