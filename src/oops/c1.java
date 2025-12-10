package oops;

class c2 {
	c2(){
		System.out.println("constructor");
	}
c2(int a){
	System.out.println("constructor"+a);
}
void M1() {
	System.out.println("class1");
	}
}

public class c1{
public static void main(String[] args) {
	c2 obj=new c2(5);
	c2 obj1=new c2();
	obj.M1();
	
	
}
		

	}


