class Solution {
    public boolean canAliceWin(int n) {
        int j=10;
        boolean win=false;
        while(n>0){
            if(n-j<0) break;
            n-=j;
            if(!win) win=true;
            else win=false;
            j--;
        }
        return win;
    }
}