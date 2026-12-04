//using elemination way to find celebrity

class Solution {
    public int celebrity(int mat[][]) {
        int top = 0,down = mat.length-1;
        
        while(top<down){
            if(mat[top][down]== 1 && mat[down][top]==1){
                top++;
                down--;
            }else if(mat[top][down]==1){
                top++;
            }else{
                down--;
            }
        }
        
        if(top>down)return -1;
        
        for(int i =0;i<mat[0].length;i++){ // here check that does choosen top == down is confirmed celeberity row == 0and col == 1
            if(top == i)continue;
            if(mat[top][i]!=0 || mat[i][top]!=1)return -1;
        }
        return top;
    }
}
