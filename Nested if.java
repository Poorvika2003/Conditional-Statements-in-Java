4.Nested if

class Nestedif
{
	public static void main(String[] args)
	{
		int a = 5;
		if (a <= 10)
		{
			system.out.println("Inside outer if");
			if ( a == 5)
			{
				system.out.println("a is equal to 5");
			}
			else
			{
				system.out.println("a is not equal to 5");
			}
		}
		else
		{
			system.out.println("a is greater than 10");
		}
	}
}
			