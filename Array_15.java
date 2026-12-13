class Array_15
{
	public static void main(String[] args)
	{
		int arr[] = {10 , 5 , 20 , 80 , 30};
		int min = arr[0];
		int second_small = arr[0];
		int i = 1;

		for(i = 0 ; i < arr.length ; i++){
			if(min > arr[i]){
				min = arr[i];
			}
		}

		for(i = 0 ; i < arr.length ; i++){
			if(second_small > arr[i] && min < arr[i]){
				second_small = arr[i];
			}
		}
		System.out.println("Smallest: " + min);
		System.out.println("Second Smallest:" + second_small);
	}
}