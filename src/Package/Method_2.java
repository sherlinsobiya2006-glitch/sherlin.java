package Package;

public class Method_2 {
	void Meth2(String fname,String lname) {
		System.out.println(fname+lname);
	}
	public static void main (String[]args) {
	Method_2 obj=new Method_2();
	obj.Meth2("SHERLIN","SOBIYA");
	Method_2 n=new Method_2();
	n.Meth2("jeevan","benadict");
	Method_2 g=new Method_2();
	g.Meth2(null, null);
	}
	

}
