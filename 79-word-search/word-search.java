class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(search(board,word,0,i,j)){
                    return true;
                }
            }
        }
        return false;
    }
 
    public boolean search(char[][] board,String word,int index,int r,int c){
        if(index==word.length()){
            return true;
        }
        if(r<0||c<0||r>=board.length||c>=board[0].length||board[r][c]!=word.charAt(index)){
            return false;
        }
        char temp=board[r][c];
        board[r][c]='#';

        boolean found=(search(board,word,index+1,r+1,c)||search(board,word,index+1,r-1,c)||search(board,word,index+1,r,c+1)||search(board,word,index+1,r,c-1));
        
        board[r][c]=temp;
        return found;
    }
   
}