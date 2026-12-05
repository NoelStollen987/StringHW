import java.util.Scanner;

public class MethodsPractice {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        // 7
        String word1 = "Practiiiiiiiice";
        int c1 = 0;
        String vow1 = "aeiou";
        String lword1 = word1.toLowerCase();

        for (int i = 0; i < lword1.length(); i++) {
            char ch = lword1.charAt(i);
            if (vow1.indexOf(ch) != -1) {
                c1++;
            }
        }

        System.out.println(c1);
        System.out.println();


        //    8
        String word2 = "rat312239684";
        String ints2 = "1234567890";
        int c2 = 0;
        for (int i = 0; i < word2.length(); i++){
            char ch2 = word2.charAt(i);
            for (int j = 0; j < ints2.length(); j++){
                char int2 = ints2.charAt(j);
                if (ch2 == int2)
                    c2++;
            }
        }
        System.out.println(c2);
        System.out.println();


//        9
        String word3 = "1234567890rsf";
        String rword3 = "";
        for (int i = word3.length() - 1; i > -1; i--){
            rword3 += word3.charAt(i);
        }
        System.out.println(rword3);
        System.out.println();


//        10
        String word4 = "refer";
        String rword4 = "";
        int s4 = 0;
        for (int i = word4.length() - 1; i > -1; i--){
            rword4 += word4.charAt(i);
        }
        for (int i = 0; i < word4.length(); i++){
            if (word4.charAt(i) == rword4.charAt(i)) s4++;
        }
        if (s4 == word4.length()) System.out.println("Polindrome");
        else System.out.println("Not polindrome");
        System.out.println();


//        11
        String word5 = "   Java   is   not   fun  ";
        int c5 = 0;
        for (int i = 0; i < word5.length(); i++) {
            char ch5 = word5.charAt(i);
            if (ch5 != ' ' && (i == 0 || word5.charAt(i - 1) == ' ')) {
                c5++;
            }
        }
        System.out.println(c5);
        System.out.println();


//        12
        String word6 = "1342345456782390rsf";
        int com6 = 0;
        char most6 = ' ';
        for (int i = 0; i < word6.length(); i++){
            int schar6 = 0;
            for (int j = 0; j < word6.length(); j++){
                if (word6.charAt(j) == word6.charAt(i)) schar6++;
            }
            if (schar6 > com6){
                com6 = schar6;
                most6 = word6.charAt(i);
            }
        }
        System.out.print("Most common: " + most6 + " repeated " + com6 + " times");
    }

}
