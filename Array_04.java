class Array_04
{
	public static void main(String[] args)
	{
		//Declare and Initialize an Array of integers
		int[] numbers = {10, 20, 30, 40, 50};

		System.out.println("Origonal Array:");
		printArray(numbers);

		//Acessing elements of the array
		System.out.println("\nElement at index 2 :" + numbers[2]);

		//Modifiying an element of the array
		numbers[3] = 45;

		System.out.println("\nModified Array:");
		printArray(numbers);

		//calculate the sum of elements of an array
		int sum = calculateSum(numbers);
		System.out.println("\nSum of elements in the Array: "+ sum);

	}
	public static void printArray(int arr[])
	{
		for(int i = 0; i < arr.length; i++){
			System.out.println(arr[i] + " ");
		}
		System.out.println();
	}
	//method to calculate the sum of elements in an array

	public static int calculateSum(int[] arr)
	{
		int sum = 0;
		for(int num : arr){
			sum += num;
		}
		return sum;
	}
}