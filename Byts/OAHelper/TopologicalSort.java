import java.util.ArrayList;
import java.util.List;

public class TopologicalSort {
   static List<Integer> solve(int nodeCount,int edgeCount, int[] [] edges)
{
    ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
    for(int i=0;i<n+1;i++)
    {
        adj.add(new ArrayList<>());
    }
    
    int [] indeg=new int[n+1];
    for(int [] indeg: edges)
    {
        int u=edge[0];
        int v=edge[1];
        indeg[v];
        adj.get(u).add(v);
        
    }
    
    List<Integer> ans=new ArrayList<>();
    priorityQueue<Integer> q=new priorityQueue<>();
    for(int i=0;i<n+1;i++)
    {
        if(indeg[i]==0)
        {
            q.offer(i);
        }
    }
    while(!=q.isEmpty())
    {
        int node=q.poll();
        ans.add(node);
        for(int a:adj.get(node))
        {
            indeg[a]--;
            if(indeg[a]==0)
            {
                q.offer(a);
            }
        }
    }
    
    if(ans.size()==n) return ans;
    List<Integer> temp=new ArrayList<>();
    temp.add(-1);
    return temp;
    
}
}

