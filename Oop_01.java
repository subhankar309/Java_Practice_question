class Oop_01{
	int id ;
	String name;

	//constructor to initialize
	Oop_01(int id , String name){
		this.id = id;
		this.name = name;

	}
	void display(){
		System.out.println(id + " " + name);
	}
	public static void main(String[] args){
		Oop_01 o = new Oop_01(10 , "Subha");
		o.display();
	}
}