package basic;

import java.util.Scanner;

public class input {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your surname:");
		char name =sc.next().charAt(0);
		//sc.nextline();
		System.out.println("enter your name:");
		String name =sc.nextLine()
		System.out.println("enter your age:");
		int age =sc.nextInt(); 
		System.out.println("enter a float value:");
		float f=sc.nextFloat();
		System.out.println("enter the double value:");
		double d1=sc.nextDouble();
		System.out.println("enter the short value:");
		short s1=sc.nextShort();
		System.out.println("enter a byte value:");
		byte b=sc.nextByte();
		

	}

}
