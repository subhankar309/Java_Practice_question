class Employee{
	int id;
	String name;
	int salary;
	int age;
	
	Employee(int id , String name , int salary , int age){
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.age = age;
	}
	void display(){
		System.out.println(id +" "+name+" "+salary+" "+age);
	}
	public static void main(String[] args)
	{
		Employee E1 = new Employee(1 , "Honest" , 20000 , 20);
		E1.display();
	}
}
