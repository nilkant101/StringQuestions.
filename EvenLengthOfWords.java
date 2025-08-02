
// Q8 wajp to identify even length of words in given string 


public class EvenLengthOfWords {
    public static void main(String[] args) {
        String s="java Is Programming Language";
        String[] s1=s.split(" ");

        for(int i = 0; i<s1.length;i++){
            if(s1[i].length()%2==0){
                System.out.println(s1[i]);
            }
        }

    }
}
