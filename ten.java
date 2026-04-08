import java.util.Scanner;

public class ten {

    public static void wordcounter(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = sc.nextLine();


        int characters = text.length();
        int words = text.trim().split("\\s+").length;
        int lines = 1;

        System.out.println("Characters: " + characters);
        System.out.println("Words: " + words);
        System.out.println("Lines: " + lines);
    }



    public static void main(String[] args) {
        wordcounter();
    }
    
}
