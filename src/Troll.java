public class Troll {
    public static String disemvowel(String str) {
        String vowels = "AEIOUaeiou";
        StringBuilder strVowelsRemoved = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char charInStr = str.charAt(i);

            if (vowels.indexOf(charInStr) == -1) {
                strVowelsRemoved.append(charInStr);
            }
        }
        return strVowelsRemoved.toString();
    }
}