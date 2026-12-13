class Array_13
{
	public static void main(String[] args)
	{
		int arr[] = {10,50,20,80,30};
		int max = arr[0];
		int second_max = arr[0];

		for(int i = 0; i < arr.length ; i++)
		{
			if(arr[i] > max)
			{
				max = arr[i];
			}
			
		}	
		for(int i = 0; i < arr.length ; i++)
		{
			if(arr[i] > second_max && arr[i] < max)
			{
				second_max = arr[i];
			}
		}
		System.out.println("1st Largest Elemnt:" + max);
		
		System.out.println("Second Largest Number:"+ second_max);
			
	}
}