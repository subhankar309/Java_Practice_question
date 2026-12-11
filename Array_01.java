class Array_01
{
	public static void main(String[] args)
	{
		int arr[] = {10 , 20 , 30 , 40};
		System.out.println("Primitive Array: ");
		for(int num : arr){
			System.out.print(num + " ");
		}
		System.out.println();

		String[] names = {"Subha" , "Jyoti" , "Archana" , "Gunjan"};
		System.out.println("Reference Array");
		for(String name : names){
			System.out.print(name+" ");
		}
	}
}