class Solution {
    public String[] findRelativeRanks(int[] s) {
        int n = s.length;
        String[] res = new String[n];
        Integer[] id = new Integer[n];
        for(int i=0;i<n;i++) id[i] = i;
        Arrays.sort(id,(a,b)-> Integer.compare(s[b],s[a]));
        // PriorityQueue<int[]> p = new PriorityQueue<>((a,b)->{
        //     return Integer.compare(b[0],a[0]);
        // });
        // for(int i=0;i<n;i++){
        //     p.add(new int[]{score[i],i});
        // }
        String temp = " Medal";
        for(int i=0;i<n;i++){
            // int[] a = p.poll();
            int idx = id[i];
            if(i == 0) res[idx] = "Gold" + temp; 
            else if(i == 1) res[idx] = "Silver"+temp;
            else if(i == 2) res[idx] = "Bronze"+temp;
            else res[idx] = String.valueOf(i+1);
        }
        return res;
    }
}