package secondpackage;

public class Arraya4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        int[] arr = {1, -1, 0, 2, -3};

		        int positive = 0, negative = 0, zero = 0;

		        for (int num : arr) {
		            if (num > 0) {
		                positive++;
		            } else if (num < 0) {
		                negative++;
		            } else {
		                zero++;
		            }
		        }

		        System.out.println("Positive: " + positive);
		        System.out.println("Negative: " + negative);
		        System.out.println("Zero: " + zero);
		    }


	}


