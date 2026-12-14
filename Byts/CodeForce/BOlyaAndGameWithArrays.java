import java.util.*;
public class BOlyaAndGameWithArrays {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int ac=sc.nextInt();
            int fm[]=new int[ac];
            int sm[]=new int[ac];
            for(int i=0;i<ac;i++)
            {
                int n=sc.nextInt();
                int arr[]=new int[n];
                for(int j=0;j<n;j++)
                {
                    arr[j]=sc.nextInt();
                }
                Arrays.sort(arr);
                fm[i]=arr[0];
                sm[i]=arr[1];
            }
            Arrays.sort(fm);
            Arrays.sort(sm);
            int sum=0;
            for(int i=1;i<ac;i++)
            {
                sum+=sm[i];
            }
            sum+=fm[0];
            System.out.println(sum);
        }
    }
}