package firstpackage;

import java.util.Scanner;

public class Firstandlast {
 
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter any four digit number");
		int a=Sc.nextInt();
		int firstnumber=a/1000;
		int secondnumber=(a/100)%10;
		int thirdnumber=(a%100)/10;
		int fourthnumber=a%10;
		int b=firstnumber+fourthnumber;
		int c=thirdnumber-secondnumber;
		int d=b*c;
		System.out.println( "addition of first and last number:" +b);
		System.out.println( "substraction of third and second number:" +c);
System.out.println("result is :" + d);	
		Sc.close();
	}
}
