class Student{
	int rollNo;
	String name;
	Student(int rollNo , String name){
		this.rollNo = rollNo;
		this.name = name;
	}
}
class Array_03
{
	public static void main(String[] args)
	{
		Student[] arr = new Student[3];

		arr[0] = new Student(1 , "Rahul");
		// arr[1] = new Student(2, "Subhankar);
		arr[1] = new Student(2 , "Subhankar");
		arr[2] = new Student(3, "Jyoti");

		for(Student s : arr){
			System.out.println(s.rollNo + " " + s.name);
		}

	}
}