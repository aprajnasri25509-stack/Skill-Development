import java.util.*;
class Prime{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        int f=0;
        if(n==0||n==1){
            System.out.println("neither prime nor composite");
        }
        else{
            for(int i=2;i<n/2;i++){
                if(n%i==0){
                   f=1;
                    break;
                }
            }
            if(f==1){
                System.out.println("not a prime number");
            }
            else{
                System.out.println("prime number");
            }
        }
    }
}