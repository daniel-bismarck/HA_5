package h2;

public class H2_main {
	public static void main(String[] args)	{
		int n = 141423298;
		int digits = 0;
		
		int[] a = new int[9];
		
		int temp = n;
		
		if(temp == 0)	{
			digits = 1;
		}
		else	{
			while(temp > 0)	{
				digits++;
				temp = temp/10;
			}
		}
		System.out.println(digits);

		for(int i = digits;i > 0;i--)	{
			temp = n;
			int temp2 = 1;
			for(int j = 1;j < i;j++)	{
				temp /= 10;
				temp2 *= 10;
			}
			a[9-i] = temp;
			n = n - (temp * temp2);
		}

		System.out.print(a[0]);
		for(int i = 1;i < 9;i++)	{
			System.out.print(" | " + a[i]);
		}
	}
}
