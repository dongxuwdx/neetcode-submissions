class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int up = 0;
        int down = matrix.length-1;
        int index = 0;
        while(up<=down){
            int mid = (up + down)/2;
            if(matrix[mid][0]<=target){
                up = mid + 1;
                index = mid;
            }else{
                down = mid - 1;
            }
        }
        System.out.println(index);
        int left = 0;
        int right = matrix[0].length-1;
        while(left<=right){
            int mid = (left + right)/2;
            if(matrix[index][mid]==target){
                return true;
            }else if(matrix[index][mid]<target){
                left = mid + 1;
            }else{
                right = right - 1;
            }
        }
        return false;
    }
}
