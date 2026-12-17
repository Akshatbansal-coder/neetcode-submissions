class Solution {
    public int maxArea(int[] heights) {
        int a=0;
        int b=heights.length-1;
        int area=0;

        while(a<b){
            int g=(b-a)*Math.min(heights[a],heights[b]);
            area=Math.max(area,g);

            if(heights[a]>heights[b]){
                b--;
            }
            else{
                a++;
            }


        }
        return area;


    }
}
