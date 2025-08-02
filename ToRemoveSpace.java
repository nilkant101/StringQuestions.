public class ToRemoveSpace {
    public static void main(String[] args) {
        String s = "Java is a programming Language";
        String s1 ="";
        int count = 0;
        for(int i = 0; i<s.length();i++){
            char ch = s.charAt(i);
            if(ch == ' '){
                count++;
            }
        }
        System.out.println("The spaces are : " count);
    }
}
