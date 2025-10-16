package secondpackage;

public class Sumofpairs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1, 3, 4, 6, 5};
        int sum = 9;

        System.out.print("Pairs: ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == sum) {
                	
         System.out.print( "(" + arr[i] + "," + arr[j] + ") ");
                }
            }
        }

	}

}
