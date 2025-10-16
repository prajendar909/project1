package secondpackage;

public class Arrays6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  int[] n= {1,2,3,0,7,6,0};
  int temp=0;
  for(int i=0;i<n.length;i++) {
	  if(n[i]!=0) {
	  n[temp]=n[i];
	  temp++;
  }}
  while(temp<n.length) {
	  n[temp]=0;
	  temp++;
	  
  }
  for(int num:n) {
	  System.out.print(num+" ");
  }
	}

}
