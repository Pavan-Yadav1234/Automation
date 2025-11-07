package Corejava;

public class Operators {

	public static void main(String[] args) {
		
		// Arithmetic Operators
		int a=20;
		int b=40;
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		
		// Comparison Operators
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a!=b);
		System.out.println(a==b);
		
		// Logical Operators
		boolean P=true;
		boolean Q=false;
		System.out.println(P&&Q);
		System.out.println(P||Q);
		System.out.println(!P);
		System.out.println(!Q);
		
		// Incremental and Decremental Operators
		
		int i=10;
		i++;
		System.out.println(i); //i=11;
		i--;
		System.out.println(i); //i=10;
		i+=5;
		System.out.println(i); //i=15;
		++i;
		System.out.println(i); //i=16;
		i=i+5;
		System.out.println(i); //i=21;
		i-=1;
		System.out.println(i); //i=20;
		

	}

}
