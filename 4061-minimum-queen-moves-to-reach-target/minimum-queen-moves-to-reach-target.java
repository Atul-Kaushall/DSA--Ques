class Solution {
    public int minQueenMoves(int[] source, int[] target) {
        int sorow=source[0];
        int socol=source[1];
        int tarrow=target[0];
        int tarcol=target[1];

        if(sorow==tarrow && socol==tarcol){
            return 0;
        }

        if(sorow==tarrow){
            return 1;
        }

        if(socol==tarcol){
            return 1;
        }
        if(Math.abs(sorow-tarrow)==Math.abs(socol-tarcol)){
            return 1;
        }

        return 2;
        
        
    }
}
