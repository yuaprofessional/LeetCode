class Solution {
    public String removeDigit(String number, char digit) {

        int i = 0;
        int lastIndex = -1;

        while(i < number.length()) {

            if(number.charAt(i) == digit) {

                lastIndex = i;

                if(i + 1 < number.length() &&
                   number.charAt(i) < number.charAt(i + 1)) {

                    return number.substring(0, i) +
                           number.substring(i + 1);
                }
            }

            i++;
        }

        return number.substring(0, lastIndex) +
               number.substring(lastIndex + 1);
    }
}