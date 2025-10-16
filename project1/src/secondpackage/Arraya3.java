package secondpackage;

import java.rmi.Remote;

public class Arraya3 {

	public static void main (String[] args)
	{
		// TODO Auto-generated method stu
	int[] nums= {0,1,0,3,12,12,3,5,0,9};
	int temp=0;
	System.out.print("[");
	for(int i=0;i<nums.length;i++) {
	if(nums[i]!=0) {
		
		nums[temp]=nums[i];
		temp++;			
	}}
	while(temp<=nums.length) {
		nums[temp]=0;
		temp++;
	}
	for(int num:nums) {
		System.out.print(num+",");
		
	}
	System.out.println("]");
	}}    