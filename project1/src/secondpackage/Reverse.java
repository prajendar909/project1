package secondpackage;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int[] a={1, 2, 3, 4, 5};
       System.out.print("[");
       for(int i=a.length-1;i>=0;i--) {
    	  System.out.print( +a[i] + "," ); 
    	   
       }
       System.out.print("]"); 
	}

}
