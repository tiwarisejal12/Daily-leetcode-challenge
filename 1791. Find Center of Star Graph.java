class Solution{
  public static int findCenter(int[][] edges){
        if(edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1]){
          return edges[0][0];
        }
    else{
      return edges[0][1];
    }
  }
  public static void main(String[] args){
    int[][] edges={{1,2},{5,1},{1,3},{1,4}};
     Solution obj=new Solution();
    System.out.println("Center element:"+obj.findCenter(edges));
  }
}
