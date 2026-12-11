class Solution {
    public int towerOfHanoi(int n, int from, int to, int aux) {
        if (n == 0) {
            return 0;
        }
        int movesFromAux = towerOfHanoi(n - 1, from, aux, to);
        int movesToTarget = towerOfHanoi(n - 1, aux, to, from);
        return movesFromAux + 1 + movesToTarget;
    }
}
