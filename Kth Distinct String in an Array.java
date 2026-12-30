import java.util.HashMap;

 class Solution {
    public String kthDistinct(String[] arr , int k){
        HashMap<String , Integer> map=new HashMap<>();

        for(String s:arr){
            if(map.containsKey(s)){
                map.put(s,map.get(s)+1);
            }
            else{
                map.put(s,1);
            }
        }
        for(String s:arr){
            if(map.get(s)==1){
                k--;
            
            if(k==0){
                return s;
            }
            }
        }
        return "";
    }
    public static void main(String[] args){
        String[] arr={"a","b","c","b","c","d"};
         int k=2;
         Solution obj=new Solution();
         
         System.out.println(obj.kthDistinct(arr,k));


    }
}