import java.util.*;
class Duplicates
{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n;
        LinkedHashSet <Integer> numbers=new LinkedHashSet<>();
        n=s.nextInt();
        for(int i=0;i<n;i++)
        {
            numbers.add(s.nextInt());
        }
        for(int num : numbers)
        {
            System.out.print(num);
        }

    }
}