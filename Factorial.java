mport java.util.*;
class Factorial
    {
       int fact(int n)
        {
            if(n==0|| n==1)
                return 1;
            else 
                return n*fact (n-1);
        }
    }
class Main
    {
        public static void main(String[] args)
        {
            Factorial f=new Factorial();
            int n;
            Scanner s=new Scanner(System.in);
            n=s.nextInt();
            System.out.println("factorial="+f.fact(n));
        }
    }
