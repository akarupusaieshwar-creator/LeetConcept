class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        HashMap<Integer,Integer> map = new HashMap<>();
        boolean[] used = new boolean[nums2.length];

        for(int i : nums1){
            for(int j=0;j<nums2.length;j++){
                if(i == nums2[j] && !used[j]){
                    map.put(i,map.getOrDefault(i,0)+1);
                    used[j] = true;
                    break;
                }
            }
        }
        int s = 0,j = 0;
        for(int i : map.keySet()){
            s += map.get(i);
        }
        int[] arr = new int[s];
        // System.out.println(map);
        for(int i : map.keySet()){
            while(map.get(i) > 0){
                arr[j++] = i;
                map.put(i,map.get(i)-1);
            }
        }
        // System.out.println(Arrays.toString(arr));
        return arr;
    }
}