class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int top =0,bottom = matrix.length-1;
        int left=0, right = matrix[0].length-1;
        List<Integer> li= new ArrayList<>();


        while(top<=bottom && left<=right){//jab tak top bottom sai or left right sai chota 
            for(int i = left ;i<=right ;i++)//1,2,3
                li.add(matrix[top][i]);
            top++;
            for(int j =top  ;j<=bottom ;j++)
                li.add(matrix[j][right]);
            right--;
            if (top <= bottom) {
                for (int k = right; k >= left; k--)
                    li.add(matrix[bottom][k]);
                bottom--;
            }

            if (left <= right) {
                for (int l = bottom; l >= top; l--)
                    li.add(matrix[l][left]);
                left++;
            }
        }
        return li;
    }
}