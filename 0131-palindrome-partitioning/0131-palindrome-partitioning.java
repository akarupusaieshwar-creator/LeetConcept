class Solution {
    static int[][] mat;
    static List<List<String>> res ;
    public List<List<String>> partition(String s) {
        res = new ArrayList<>();
        int n = s.length();
        mat = new int[n+1][n+1];
        for(int i=n-1;i>=0;i--){
            for(int j=i;j<n;j++){
                if(s.charAt(i) == s.charAt(j) && (j-i <= 1 || mat[i+1][j-1] == 1)){
                    mat[i][j] = 1;
                }
            }
        }
        fun(s,0,n,new ArrayList<>());

        return res;
    }
    public static void fun(String s,int idx,int n,List<String> l){
        if(idx == n){
            res.add(new ArrayList<>(l));
            return;
        }
        for(int i=idx;i<n;i++){
            if(mat[idx][i] == 1){
                l.add(s.substring(idx,i+1));
                fun(s,i+1,n,l);
                l.remove(l.size()-1);
            }
        }
    }
}