class Solution {
    public int largestRectangleArea(int[] height) {
        int max_area = 0;
        for(int i=0;i<height.length;i++){
            int l =i,r=i;
            while(l>0 &&height[l-1]>=height[i])
                l--;
            while(r<height.length-1 &&height[r+1]>=height[i])
                r++;
            System.out.println(l + " " +r);
            max_area = Math.max(max_area,height[i]*(r-l+1));
        }
        return max_area;
    }
}
