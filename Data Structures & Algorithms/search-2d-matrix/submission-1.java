class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        boolean exists = false;

        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                if(target > matrix[i][matrix[i].length - 1]){
                    break;
                }

                int low = 0;
                int high = matrix[i].length - 1;
                while(low <= high) {
                    int mid = low / 2 + high / 2;

                    if(low == high){
                        if(target == matrix[i][low]){
                            return true;
                        } else{
                            break;
                        }
                    }

                    if (target > matrix[i][mid]) {
                        low = mid + 1;
                    } else if (target < matrix[i][mid]) {
                        high = mid - 1;
                    } else {
                        return true;
                    }
                }
            }
        }

        return exists;
    }
}
