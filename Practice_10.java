class Practice_10
{
	public static void main(String[] args)
	{
		int sum = 0;
		int num = 1234;

		while(num > 0){
			int digit = num % 10;
			sum = sum + digit;
			num = num / 10;
		}
		System.out.println(sum);
		
	}
}