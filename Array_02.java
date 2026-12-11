class Array_02
{
	public static void main(String[] args)
	{
		int arr[] = {2 , 4, 6 , 8};
		
		System.out.println("Fourth Element: "+ arr[3]);

		arr[0] = 90;

		System.out.print("Array Elements: ");

		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i] + " ");
		}
		System.out.println("/nArray length:" + arr.length);
	}
}