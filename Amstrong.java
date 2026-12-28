import java.util.*;
class Amstrong
{
	public static void main(String args[])
	{
		int n;
		Scanner s=new Scanner(System.in);
		n=s.nextInt();
		int m=n,x=n;
		int count=String.valueOf(n).length();
		int rem=0,sum=0;
		while(m>0)
		{
			rem=m%10;
			sum+=Math.pow(rem,count);
			m=m/10;
		}
		if(x==sum)
		{
			System.out.println("amstrong number");
		}
		else
		{
			System.out.println("not an amstrong number");
		}
	}
}
		