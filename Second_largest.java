import java.util.*;
class Second_largest
{
    public static void main(String args[])
    {
        int a[]=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++)
        {
            a[i]=sc.nextInt();
        }
        int max=a[0];
        for(int i=0;i<5;i++)
        {
            if(a[i]>max)
            {
                max=a[i];
            }
        }
        int smax=a[0];
        for(int i=0;i<5;i++)
        {
            if(a[i]>smax && a[i]<max)
            {
                smax=a[i];
            }
        }
        System.out.println("second largst is"+smax);
    }
}