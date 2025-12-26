package practice;

import java.util.Scanner;

public class Fahrenhreit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
//		double celsius;
		System.out.println("enter the temp in celsius :");
		double celsius=sc.nextDouble();
//		double celsius=0.0;
		 
		double  fehrenheit=(celsius*1.8)+32;
		System.out.println("temp in fehrenheit:" +fehrenheit+" ");
		

	}

}
