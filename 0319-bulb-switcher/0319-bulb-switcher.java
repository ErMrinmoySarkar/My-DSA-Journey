class Solution {
    public int bulbSwitch(int n) {

        // //bruteforce approach
        // if(n == 0 || n == 1) return n;

        // //Round 1
        // boolean[] blub = new boolean[n];
        // Arrays.fill(blub, true);

        // // Round 2
        // for(int i=1; i<n; i+=2){
        //     blub[i] = false;
        // }

        // //Round 3
        // for(int i=2; i<n; i+=3){
        //     blub[i] = !blub[i];
        // }

        // for(int i=3; i<n; i++){
        //     blub[i] = !blub[i];
        // }

        // int count = 0;
        // for(int i=0; i<n; i++){
        //     if(blub[i]) count++;
        // }
        

        // return count;

        return (int)Math.sqrt(n);
    }
}