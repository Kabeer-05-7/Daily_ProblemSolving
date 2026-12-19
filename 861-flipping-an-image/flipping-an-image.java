class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int m = image.length;
        for(int i =0 ; i< m ;i++){
            int left = 0;
            int right = m-1;
            while(left<=right){
                int temp = image[i][left];
                image[i][left] = 1 - image[i][right];
                image[i][right] = 1 - temp;
                left++;
                right--;
            }
        }
        return image;
    }
}