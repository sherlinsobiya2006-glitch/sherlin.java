package Package;

public class METHOD_4 {
	public String meth (String fname,String lname) {
		return fname+lname;
	}

	public static void main(String[] args) {
		METHOD_4 obj=new METHOD_4();
		String result =obj.meth("jeevan","benadict");
		System.out.println(result);
		METHOD_4 obj1 =new METHOD_4();
		System.out.println(obj1.meth("m","sherlin"));
	

	}

}
