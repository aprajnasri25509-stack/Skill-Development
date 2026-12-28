import java.util.*;
class CharacterCount{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        int freq[]=new int[256];
        for(char c : str.toCharArray())
        {
            freq[c]++;
        }
        for(int i=0;i<freq.length;i++)
        {
            if(freq[i]>0)
            {
                System.out.println((char)i+": "+freq[i]);
            }
        }
        
    }
}