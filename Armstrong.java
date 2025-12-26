package practice;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a no.: ");
		int n=sc.nextInt();
		int originalnum=n;
		int numberofdigits=String.valueOf(n).length();
		int sumOfPowers=0;
		int tempnum=n;
		while(tempnum>0) {
			int digit=tempnum%10;
			sumOfPowers+=Math.pow(digit, numberofdigits);
			tempnum/=10;
			
		}
		if(sumOfPowers==originalnum) {
			System.out.println("no. is armstrong");
		}
		else {
			System.out.println("no.is not armstrong");
		}

	}

}
