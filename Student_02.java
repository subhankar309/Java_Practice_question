//Parameterizzed Constructor
class Student_02{
	String name;
	int id;

	//parameterized Constructor

	Student_02(String name , int id){
		this.name = name;
		this.id = id;
	}
	public static void main(String[] args){
		Student_02 std = new Student_02("Honest",  1);
		System.out.println("Name: " + std.name);
		System.out.println("Id: " + std.id);
	}
}