class Solution {
    public int minimumBuckets(String hamsters) {
        char[] A = hamsters.toCharArray();
        int n = A.length;
        for(int i=0; i<n; i++){
            if(A[i]=='H'){
                if(i>0 && A[i-1]=='B'){
                    continue;
                }
                if(i+1<n && A[i+1] == '.'){
                    A[i+1] = 'B';
                }
                else if(i>0 && A[i-1]=='.'){
                    A[i-1] = 'B';
                }
                else{
                    return -1;
                }
            }
        }
        int count = 0;
        for(char c: A){
            if(c=='B'){
                count++;
            }
        }
        return count;
    }
}