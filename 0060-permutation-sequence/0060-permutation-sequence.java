class Solution {
    public String getPermutation(int n, int k) {
     List<Integer>ls=new ArrayList<>();
     int fact=1;
     for(int i=1;i<=n;i++){
        ls.add(i);
        if(i<n){
            fact*=i;
        }
     }  
     k--;
     StringBuilder st=new StringBuilder();

     while(0<n){
        int index=k/fact;
        st.append(ls.get(index));
        ls.remove(index);
        k=k%fact;
        n--;
        if(n>0){
            fact=fact/n;
        }
     }
   return st.toString();
    }
}