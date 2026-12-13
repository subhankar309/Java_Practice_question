class Array_11
{
	public static void main(String[] args)
	{
		int []arr = {10, 20, 30, 50, 67};
		int even = 0;
		int odd = 0;
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] % 2 == 0){
				 even++;
			}
			else{
				 odd++;
			}
		}
		System.out.println("Total Even Numbers:" + even);
		System.out.println("Total Odd Number:" + odd);
	}
}