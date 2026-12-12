class Solution {
    public boolean isValid(String word) {
        if(word.length() < 3)
            return false;

        boolean vowel = false, consonant = false;

        for(char ch : word.toLowerCase().toCharArray()) {
            if(Character.isLetter(ch)) {
                if("aeiou".indexOf(ch) != -1)
                    vowel = true;
                else
                    consonant = true;
            }
            else if(!Character.isDigit(ch))
                return false;
        }

        return vowel && consonant;
    }
}