package practice;

import java.util.Scanner;

public class Count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int count=0;
		int temp=n;
		if(temp==0) {
			count=1;
		}
		else {
			while(temp>0) {
				temp/=10;
				count++;
			}
		}
		System.out.println("no.of digits in a given no.is:"+count);
		

	}

}
