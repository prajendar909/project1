package firstpackage;

import java.util.Scanner;


public class Demo1 {
	
	public static void main(String[] args)
	{
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter your first number");
		
		int a=Sc.nextInt();
		System.out.println("enter your second number");
		
		int b=Sc.nextInt();
		
		
		System.out.println("enter an operator");
		
		char c=Sc.next().charAt(0);
		switch(c) {
		case '+':{
			System.out.println(a+b);
			break;
		}
		case '-':{
			System.out.println(a-b);
			break;
			
		}
		case '/':{
			System.out.println(a/b);
			break;
		}
		case '%':{
		System.out.println(a%b);
		break;
		}
		case '*':{
			System.out.println(a*b);
		}
		
		
		default:{
			System.out.println("error");
		}
		Sc.close();
		
		}}
	}
			
		
		
		
		
		
		
		
		
		
		
		
		
		

		
			
		
			
		
	
	

