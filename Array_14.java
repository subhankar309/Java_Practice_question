class Array_14
{
	public static void main(String[] args)
	{
		int arr[] = {15 , 40 , 25 , 90 , 60};

		int max = arr[0];
		int second_max = arr[0];
		int i = 0;

		while(i < arr.length){
			if(max < arr[i])
			{
				max = arr[i];
			}
			i++;
		}

		i = 0;
		while(i < arr.length)
		{
			if(arr[i] > second_max && arr[i] < max){
				second_max = arr[i];
			}
			i++;
		}

		System.out.println("1st largest Element: "+ max);
		System.out.println("Seconf largest Element: "+second_max);
	}
}