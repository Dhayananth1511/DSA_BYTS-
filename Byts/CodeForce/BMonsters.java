import java.util.*;
public class BMonsters {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in) ;
    int t = sc.nextInt() ;
    for(int qi = 0 ; qi < t ; qi++)
    {
        int n = sc.nextInt() ;
        int k = sc.nextInt() ;
        int[][] arr = new int[n][2] ;
        for(int i = 0 ; i < n ; i++)
        {
            int a = sc.nextInt() ;
            arr[i][0] = (a % k == 0) ? k : a % k ;
            arr[i][1] = i+1 ;
        }
        Arrays.sort(arr,(a,b) -> {
            if(a[0] != b[0]) return b[0] - a[0] ;
            return a[1] - b[1] ; 
        }) ;
        for(int i = 0 ; i < n ; i++)
        {
            System.out.print(arr[i][1] + " ") ;
        }
        System.out.println() ;
    }
}
}