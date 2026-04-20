import java.util.Scanner;

public class VowelConsonant {

    public static int[] countVC(String text) {
        int v = 0, c = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            if ("aeiou".indexOf(ch) != -1)
                v++;
            else if (ch >= 'a' && ch <= 'z')
                c++;
        }

        return new int[]{v, c};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        int[] res = countVC(text);

        System.out.println("Vowels = " + res[0]);
        System.out.println("Consonants = " + res[1]);
    }
}