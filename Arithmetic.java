package practice;

public class Arithmetic {
	public static void main(String args[]) {
		int a=54;
		int b=41;
		switch('/') {
		case '+':
			int add=a+b;
			System.out.println(add);
			break;
		case '-':
			int sub=a-b;
			System.out.println(sub);
			break;
		case'*':
			int mul=a*b;
			System.out.println(mul);
			break;
		case'/':
			int div=a/b;
			System.out.println(div);
			break;
			default:
				System.out.println("invalid operation");
		
		
		}
	}

}
