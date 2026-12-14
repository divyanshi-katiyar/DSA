class Solution {
public:
    int xorOperation(int n, int start) {
        int res=0;
        vector<int>ans(n);
        for(int i=0;i<n;i++){
            ans[i]=start+2*i;
        }
        int xor1=0;
        for(int i=0;i<n;i++){
            xor1=xor1^ans[i];
        }
        return xor1;

    }
};