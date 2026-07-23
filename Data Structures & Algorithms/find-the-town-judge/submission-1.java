class Solution {
    public int findJudge(int n, int[][] trust) {
        // Go through the trusts Array
        // I mean you can solve this using Graph structure. 
        // For now try to solve it by doing simple looping.

        int townJudge = trust[0][1];

        for (int i=1; i < trust.length; i++) {
            int ai = trust[i][0];
            int bi = trust[i][1];

            if (townJudge != bi) {
                return -1;
            }
        }

        return townJudge;
    }
}