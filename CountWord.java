
// Q6 wajp to count the charector present in string print the count along with the word
public class CountWord {
    public static void main(String[] args) {
        String s = " java is a Programming Language";

        String s1[] = s.split(" ");
        // for(int i =0; i<s1.length; i++){
        //     System.out.println(s1[i]+ "-->" + s1[i].length());
        // }

        for(int i=0; i<s1.length;i++){
            int count = 0;
            for(int j = 0; j<s1[i].length();j++){
                count++;
            }
            System.out.println(s1[i]+"--->"+count);
        }


    }
}
