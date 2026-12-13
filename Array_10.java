class Array_10
{
	public static void main(String[] args)
	{
		int []arr = {10,30,56,77,89};

		for(int i = 0; i < arr.length; i++){
			if(arr[i] % 2 == 0){
				System.out.println(arr[i] + " is Even");
			}
			else{
				System.out.println(arr[i] + "is Odd");
			}
		}
	}
}