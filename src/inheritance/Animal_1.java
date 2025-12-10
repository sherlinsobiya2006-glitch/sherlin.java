package inheritance;

 class Animal_2{
void eat() {
	System.out.println("animal is eating");
}
}
class cat_1 extends Animal_2{
	void meow() {
		System.out.println("cat is meowing");
	}
}
class DOG_1 extends Animal_2{
	void bark(){
		System.out.println("dog is barking");
	}
}

class Animal_1{
public static void main(String[]args) {
	Dog dog=new Dog();
	dog.eat();
	dog.bark();
	cat_1 cat=new cat_1();
	cat.eat();
	cat.meow();
}
}
	
