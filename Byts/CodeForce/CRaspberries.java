import java.util.*;

public class CRaspberries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        int t = sc.nextInt() ;
        while(t-- > 0)
        {
            int n = sc.nextInt() ;
            int k = sc.nextInt() ;
            int[] arr = new int[n] ;
            int even = 0 ;
            int ans = Integer.MAX_VALUE ;
            boolean divi = false ;
            for(int i = 0 ; i < n ; i++)
            {
                arr[i] = sc.nextInt() ;
                if(arr[i] % k == 0) divi = true ;
                if(arr[i] % 2 == 0) even++ ;
                ans = Math.min(ans , k -(arr[i] % k)) ;
            }
            if(divi) System.out.println(0) ;
            else if(k == 4)
            {
                if(even >= 2) System.out.println(Math.min(ans ,0)) ;
                else if(even == 1) System.out.println(Math.min(ans ,1)) ;
                else System.out.println(Math.min(ans ,2)) ;
            }
            else System.out.println(ans) ;
            
        }
    
    }
}