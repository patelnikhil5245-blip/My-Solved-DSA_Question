class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n=arr.length;
        List<Integer>ls= new ArrayList<>();
        int i=0,j=n-1;
         while(j-i+1>k){
            if(Math.abs(arr[i]-x)>Math.abs(arr[j]-x)){
              i++;
         } else{
           j--;
         }

        }
        for(int p=i;p<=j;p++){
            ls.add(arr[p]);
        }
        return ls;
    }
}