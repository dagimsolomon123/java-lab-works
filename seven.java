public class seven {
    public static void printMatrix(int[][] matrix){
        for(int i=0 ;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(matrix[i][j] + " ");
                
            }
            System.out.println();
        };
        System.out.println();
        
    }
    public static void matrixsummultiplication(){
        int[][] matrix1={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        int[][] matrix2={
            {1,7,4},
            {2,6,3},
            {7,9,2}
        };

        int[][] sum = new int [3][3];

        for(int i=0 ;i<3;i++){
            for(int j=0;j<3;j++){
                sum[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        };
        int [][] multipilication = new int[3][3];
        for(int q=0;q<3;q++){
            for(int z=0;z<3;z++){
                multipilication[q][z] += matrix1[q][z] * matrix2[q][z];
            }
        }
        System.out.println("Matrix 1:");
        printMatrix(matrix1);

        System.out.println("Matrix 2:");
        printMatrix(matrix2);

        System.out.println("Sum of matrices:");
        printMatrix(sum);

        System.out.println("Product of matrices:");
        printMatrix(multipilication);
    }
    
    public static void main(String[] args) {
        matrixsummultiplication();
    }
}
