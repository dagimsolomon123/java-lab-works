
public class thirdquestion {
    public static void arrayoperation(){
        int arr[] = {10, 5, 20, 8, 15};
        int largest = arr[0];
        int secondlargest = arr[0];

        for (int i=0;i<4;i++){
            if(arr[i]>largest){
                largest = arr[i];
            }
        }
        for (int i=0;i<4;i++){
            if (arr[i] > secondlargest && arr[i] != largest){
                secondlargest = arr[i];
            }
        }
        System.out.println(secondlargest);
    }

    public static void main(String[] args) {
        arrayoperation();
    }

}
