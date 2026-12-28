import java.util.*;
class Hash_set
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		LinkedHashSet<Integer> numbers=new LinkedHashSet<>();
		int n=s.nextInt();
		for(int i=0;i<n;i++)
		{
			numbers.add(s.nextInt());
		}
		System.out.println("reversed"+numbers.reversed());
	}
}
			