import java.util.*;
class Palindrome
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        String s=new StringBuilder(str).reverse().toString();
        if(str.equals(s))
        {
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }
    }
}