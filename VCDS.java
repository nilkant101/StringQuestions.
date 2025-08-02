public class VCDS {
    public static void main(String[] args) {
        String s = "Hshei,@jKL4524Djfj";
        int vowel = 0;
        int cons = 0;
        int spl = 0;
        int digit = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                switch (ch) {
                    case 'a','A','e','E','i','I','o','O','u','U':
                        vowel++;
                        break;
                    default:
                        cons++;
                }
            } else if (ch >= '0' && ch <= '9') {
                digit++;
            } else {
                spl++;
            }
        }

        System.out.println("The Vowels are: " + vowel);
        System.out.println("The Consonants are: " + cons);
        System.out.println("The Special Characters are: " + spl);
        System.out.println("The Digits are: " + digit);
    }
}
