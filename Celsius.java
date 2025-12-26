package practice;

import java.util.Scanner;

public class Celsius {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter temp in fehrenheit:");
		double fehrenheit=sc.nextDouble();
		double celsius=((fehrenheit-32)*5)/9;
		System.out.println("temp in celsius:"+celsius);

	}
	

}
