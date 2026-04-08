public class fourthquestion {

    public static void stringreversal(){
        String str = "dagim";
        char[] arr = str.toCharArray();

        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
        }
    }


    public static void main(String[] args) {
        stringreversal();
    }
    
}
