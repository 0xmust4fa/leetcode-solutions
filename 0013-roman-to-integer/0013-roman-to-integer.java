class Solution {
    public int romanToInt(String s) {
        int res = 0;

        for (int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            char nextLetter = (i + 1 < s.length()) ? s.charAt(i + 1) : ' ';

            switch (letter) {
                case 'I':
                    res += (nextLetter == 'V' || nextLetter == 'X') ? -1 : 1;
                    break;
                case 'V':
                    res += 5;
                    break;
                case 'X':
                    res += (nextLetter == 'L' || nextLetter == 'C') ? -10 : 10;
                    break;
                case 'L':
                    res += 50;
                    break;
                case 'C':
                    res += (nextLetter == 'D' || nextLetter == 'M') ? -100 : 100;
                    break;
                case 'D':
                    res += 500;
                    break;
                case 'M':
                    res += 1000;
                    break;
            }
        }
        return res;
    }
}