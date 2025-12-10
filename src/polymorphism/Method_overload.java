package polymorphism;
class poly{
	 void Display() {
		 System.out.println("Simple function");
		
	 }
void Display (int a) {
	System.out.println(a);
}
void Display (int a,int b) {
	if(a<b) {
		System.out.println(a);
	}
	else {
		System.out.println(b);
	}
}
}
public class Method_overload {
	 public static void main(String[]args) {
		 System.out.println("Method Overloading");
		 poly obj=new poly();
		 obj.Display();
		 obj.Display(5);
		 obj.Display(22,8);
		 
	 }
	 
}




