import java.util.*;
public class BEraseFirstOrSecondLetter {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);   
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            String s=sc.next();
            int arr[]=new int[26];
            int cnt=0;
            int c=0;
            for(char si:s.toCharArray())
            {
                if(arr[si-'a']==0)
                {
                    arr[si-'a']=1;
                    cnt++;
                }
               
                c+=cnt;
            }
            System.out.println(c);
        }

    }
}