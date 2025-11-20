package h3;

public class H3_main {
	public static void main(String[] args)	{
		int input = 1099;
		System.out.println(input);
		
		int[][] einheiten =  {{50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
				   			  {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}};
		
		while(input > 0)	{
			if(input >= 50000)	{
				input -= 50000;
				einheiten[1][0]++;
			}
			else if(input >= 20000)	{
				input -= 20000;
				einheiten[1][1]++;
			}
			else if(input >= 10000)	{
				input -= 10000;
				einheiten[1][2]++;
			}
			else if(input >= 5000)	{
				input -= 5000;
				einheiten[1][3]++;
			}
			else if(input >= 2000)	{
				input -= 2000;
				einheiten[1][4]++;
			}
			else if(input >= 1000)	{
				input -= 1000;
				einheiten[1][5]++;
			}
			else if(input >= 500)	{
				input -= 500;
				einheiten[1][6]++;
			}
			else if(input >= 200)	{
				input -= 200;
				einheiten[1][7]++;
			}
			else if(input >= 100)	{
				input -= 100;
				einheiten[1][8]++;
			}
			else if(input >= 50)	{
				input -= 50;
				einheiten[1][9]++;
			}
			else if(input >= 20)	{
				input -= 20;
				einheiten[1][10]++;
			}
			else if(input >= 10)	{
				input -= 10;
				einheiten[1][11]++;
			}
			else if(input >= 5)	{
				input -= 5;
				einheiten[1][12]++;
			}
			else if(input >= 2)	{
				input -= 2;
				einheiten[1][13]++;
			}
			else if(input >= 1)	{
				input -= 1;
				einheiten[1][14]++;
			}
		}
		System.out.print(einheiten[1][0]);
		for(int i = 1;i < 15;i++)	{
			System.out.print(" | " + einheiten[1][i]);
		}
	}
}
