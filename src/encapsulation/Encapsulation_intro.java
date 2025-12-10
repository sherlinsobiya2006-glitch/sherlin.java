package encapsulation;
class student {
	private int age =10;
	int age2 =28;
	public int getAge() {
		return age;
		}
	public void setAge (int newAge) {
		age =newAge;
	}
}
public class Encapsulation_intro {
	public static void main(String[]args) {
		student S = new student ();
		student B = new student ();
		System.out.println(S.age2);
		S.setAge(20);
		B.setAge(200);
		System.out.println(S.getAge());
		student S1 =new student();
		System.out.println(B.getAge());
		System.out.println(S1.getAge()); 
		
	}

}
