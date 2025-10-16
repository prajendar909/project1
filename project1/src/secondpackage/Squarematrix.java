package secondpackage;

public class Squarematrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] a = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {7, 8, 9}
	        };
		int primary=a[0][0]+a[1][1]+a[2][2];
		System.out.println("primary is:" +primary);
		int secondary=a[0][2]+a[1][1]+a[2][0];
		System.out.println("secondary is:" +secondary);
		
		
	}
}