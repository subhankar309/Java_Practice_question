//Copy Constructor

class Student_03{
	String name;

	Student_03(String name){
		this.name = name;
	}

	//copy Constructor

	Student_03(Student_03 std){
		this.name = std.name;
	}
	public static void main(String[] args){
		Student_03 std = new Student_03("Subha");

		Student_03 std1 = new Student_03(std);
		Student_03 std2 = new Student_03(std);

		System.out.println(std1.name);
		System.out.println(std2.name);
	}
}