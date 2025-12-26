package practice;

public class Average {
	public int a;
	public int b;
	public int c;
	public void average(int a,int b,int c) {
		double average=a+b+c/3;
	
	System.out.println(average);

}
public static void main(String args[]) {
	Average a=new Average();
	a.average(2, 3, 4);
}
}