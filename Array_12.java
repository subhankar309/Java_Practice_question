class Array_12
{
	public static void main(String[] args)
	{
		int[] arr = {10, 50 , 20 , 80 , 30};

		int max = arr[0];
		int i = 1;

		while( i < arr.length){
			if(max < arr[i]){
				max = arr[i];
			}
			i++;
		}
		System.out.println("Largest Elemnt:" + max);
	}
}