public class Methods
{
    public static void main(String[] args) {
        String str1 = "rAfar";
        System.out.println(isPalindrome(str1));

        String str2 = "aAbbBccc";
        System.out.println(deleteCopies(str2));

        String str3 = "bfggfb7";
        System.out.println(findFirstUnique(str3));

        String str4 = "ababaA";
        System.out.println(replaceA(str4));

        String str5 = " i love kotlin ";
        System.out.println(wordCount(str5));

        String str6_1 = "java";
        String str6_2 = "java1";
        System.out.println(isWordsEquals(str6_1,str6_2));
        System.out.println(isWordsEqualsV2(str6_1,str6_2));

        String str7 = "+7 (987) 404-52-26";
        System.out.println(isEqualsPhone(str7));

        String str8 = "hbivsbdibfs6gshhgs8.14ngdfgdoi100";
        findNumbers(str8);

        String str9 = "a   a   ";
        System.out.println(replaceSpaces(str9));

        String str10 = "galimovkamil452@gmail.com";
        System.out.println(isEmail(str10));

        String str11_name = "пирожки";
        double str11_price = 15;
        showPrice(str11_name,str11_price);

        String[] str12 = {"la","lala", "lalala"};
        System.out.println(stringMaker(str12));
    }

    public static boolean isPalindrome(String str) {
        char[] chr = str.toLowerCase().toCharArray();
        char[] revChr = new char[chr.length];
        for (int i = chr.length - 1; i >= 0; i--){
            revChr[chr.length - i - 1] = chr[i];
        }
        return String.valueOf(revChr).equals(String.valueOf(chr));
    }

    public static String deleteCopies(String str) {
        String uniques = "";
        char[] chr = str.toCharArray();
        for (char i : chr) {
            String i1 = String.valueOf(i);
            if (!uniques.contains(i1)) {
                uniques += i1;
            }
        }
        return uniques;
    }

    public static String findFirstUnique(String str) {
        char[] chr = str.toCharArray();
        for (char i : chr) {
            String i1 = String.valueOf(i);
            if (str.length() - str.replace(i1, "").length() == 1) {
                return i1;
            }
        }
        return "error!";
    }

    public static String replaceA(String str) {
        if (str.length() - str.replace("a", "").length() == 0){
            return str;
        } else {
            return str.replace("a", "@");
        }
    }

    public static int wordCount(String str) {
        return str.isEmpty() ? 0 : str.trim().length() - str.trim().replace(" ","").length() + 1;
    }

    public static boolean isWordsEquals(String str1, String str2){
        return str1.equals(str2);
    }

    public static boolean isWordsEqualsV2(String str1, String str2){
        char[] chr1 = str1.toLowerCase().toCharArray();
        char[] chr2 = str2.toLowerCase().toCharArray();
        for (int i = 0; i < str1.length() - 1; i++){
            if (chr1[i] != chr2[i]){
                return false;
            }
        }
        return str1.length() == str2.length();
    }

    public static boolean isEqualsPhone(String str) {
        return (str.matches("[+]7\\s?[(]?\\d{3}[)]?\\s?\\d{3}-?\\d{2}-?\\d{2}") || str.matches("8\\d{6}-?\\d{2}-?\\d{2}"));
    }

    public static void findNumbers(String str) {
        String str1 = str.replaceAll("[a-zA-Z]+"," ").trim();
        System.out.println(str1);
    }

    public static String replaceSpaces(String str) {
        return str.replaceAll("\\s+", " ");
    }

    public static boolean isEmail(String str) {
        return str.matches("[a-zA-Z0-9,_]+@[a-z]*.[a-z]*");
    }

    public static void showPrice(String name, double price) {
        System.out.printf("Товар: " + name + ", Цена: %.2f руб.", price);
        System.out.println();
    }

    public static String stringMaker(String[] str) {
        String res = str[0];
        for (int i = 1; i <= str.length - 1; i++) {
            res = res + "; " + str[i];
        }
        return res;
    }
}