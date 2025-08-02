
// // Q5 Wajp to count the number of charector present in a given string excluding space


// public class CountNoChar {
//     public static void main(String[] args) {
//         String s = "Java is a programming language";
//             int count = 0;
//             for(int i = 0; i<s.length();i++){
//                 char ch= s.charAt(i);
//                 if(ch (i)! == ' '){
//                     count++;
//                 }
//             }
//             System.out.println("The Space are:"+count);
//     }
// }



// Q5 Wajp to count the number of charector present in a given string excluding space


public class CountNoChar {
    public static void main(String[] args) {
        String s = "Java is a programming language";
        String s1 = "";
        s1= s.replace(" ","");
        
        System.out.println(s1.length());
        
        // way2
            int count = 0;
            for(int i = 0; i<s.length(); i++){
                // char ch= s.charAt(i);
                if(s.charAt(i)!=' '){
                    count++;
                }
            }
            System.out.println("The Space are:"+count);
    }
}