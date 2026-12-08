class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        String[] res = new String[n];
        PriorityQueue<int[]> p = new PriorityQueue<>((a,b)->{
            return Integer.compare(b[0],a[0]);
        });
        for(int i=0;i<n;i++){
            p.add(new int[]{score[i],i});
        }
        String temp = " Medal";
        for(int i=0;i<n;i++){
            int[] a = p.poll();
            int idx = a[1];
            if(i == 0) res[idx] = "Gold" + temp; 
            else if(i == 1) res[idx] = "Silver"+temp;
            else if(i == 2) res[idx] = "Bronze"+temp;
            else res[idx] = String.valueOf(i+1);
        }
        return res;
    }
}