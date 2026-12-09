//Count no of digit in a number
class Count
{
	public static void main(String[] args){
		int num = 1234;

		int count = 0;
		while(num > 0){
			count++;
			num = num / 10;
		}
		System.out.println(count);
	}
}
