public class RemoveExtaSpaces {
    public static void main(String[] args) {
        String s = " java is  A Programming    Language";
        s = s.trim();
        // System.out.println(s);
        String s1 ="";
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)==' '&& s.charAt(i+1=='')){}
            else s1=s1+s.charAt(i);
        }
        System.out.println(s);
        System.out.println(s1);
    }
}

