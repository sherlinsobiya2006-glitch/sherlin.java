package Package;

public class METHOD_3 {
	String name2()
	{
		String fname ="sherlin";
		String lname ="sobiya";
		return fname+lname;
	}
	public static void main (String[]args) {
		METHOD_3 j = new METHOD_3();
		String f=j.name2();
		System.out.println("with return type no parameter");
		System.out.println(f);
		System.out.println(j.name2());		
		
		
	}
}
