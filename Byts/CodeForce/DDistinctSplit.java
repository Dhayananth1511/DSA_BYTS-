import java.util.*;
public class DDistinctSplit {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            
            int nu=sc.nextInt();
            String n=sc.next();
            HashSet<Character> s=new HashSet<>();
            int pre[]=new int[n.length()+1];
            int suf[]=new int[n.length()+1];
            
            for(int i=0;i<n.length();i++)
            {
                s.add(n.charAt(i));
                pre[i+1]=s.size();
            }
            s.clear();
             for(int i=n.length()-1;i>=0;i--)
            {
                s.add(n.charAt(i));
                suf[i]=s.size();
            }
            int ans=0;
            for(int i=0;i<=n.length();i++)
            {
                
                 ans =Math.max(ans,pre[i]+suf[i]);
            }
            System.out.println(ans);
        }
    }
    
}
