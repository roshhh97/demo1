class Attendance {
	int i=10;
	String name="hello";
	public Attendance(int a,String name){
		System.out.println("this is a constructor");
		this.i=i;
		this.name=name;


	}
	public void step_class()
	{
		System.out.println("this is a method");
		System.out.println("printing i:"+i);
		System.out.println("printing name:"+name);
	}
}
public class Student{
	public static void main(String[] args){
		Attendance at = new Attendance (10,"hello");
		at .step_class();
	}
}