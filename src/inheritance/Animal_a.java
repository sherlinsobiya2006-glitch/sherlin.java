package inheritance;

 class Animal_a1 {
	 void eat() {
		 System.out.println("animal is eating");
	 }

}
 class Dog_a extends Animal_a1{
	 void bark() {
		 System.out.println("Dog is barking...");
	 }
 }
 class puppy_a extends Dog{
	 void weep() {
		 System.out.println("puppy is weeping");
	 }
 }
public class Animal_a{
	public static void main(String[]args) {
		puppy_a puppy= new puppy_a();
		puppy.eat();
		puppy.bark();
		puppy.weep();
		
	}
}