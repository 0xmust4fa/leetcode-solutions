class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] mapS = new int[256];
        int[] mapT = new int[256];

        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        for (int i = 0; i < sArray.length; i++) {
            if (mapS[sArray[i]] != mapT[tArray[i]]) {
                return false;
            }
            mapS[sArray[i]] = i + 1;
            mapT[tArray[i]] = i + 1;
        }
        return true;
    }
}