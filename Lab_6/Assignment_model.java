package Lab_6;
public class Assignment_model {
    public static void main(String[] args){
        int[][] matrix = {
            {12, 10, 12, 13},
            {7, 11, 8, 14},
            {6, 16, 11, 7}
        };
        int row = matrix.length;
        int col = matrix[0].length;
        // System.out.println("row : "+row);
        // System.out.println("col : "+col);
        if(row != col){
            if(row > col){
                int dummycol = row - col;
                int newcol = col + dummycol;
                InsertDummyCol(matrix, row, col, newcol, dummycol);
            }
            else{
                int dummyrow = col - row;
                int newrow = dummyrow + col;
                int[][] newMatrix = InsertDummyRow(matrix, row, col, newrow, dummyrow);
                printArray(newMatrix);
                row = newMatrix.length;
            }
        }
        else{
            rowReduction(matrix, row, col);
        }

    }

    public static void printArray(int[][] matrix) {
        for(int i=0; i<matrix.length; i++){
            for(int j=0;j<matrix[0].length; j++){
                System.out.print(matrix[i][j]+"\t");
            }
            System.out.println();
        }
    }
    public static int[][] InsertDummyRow(int[][] arr, int row, int col, int newrow, int dummyrow){
        int[][] newMatrix = new int[newrow][col];
        //Copy rows befor the dummy row
        for (int i = 0; i < row; i++) {
            System.arraycopy(arr[i], 0, newMatrix[i], 0, col);
        }
        // Insert dummy rows
        // for (int i = 0; i < dummyrow; i++) {
            // Fill dummy row with zeros 
        //     for (int j = 0; j < col; j++) {
        //         newMatrix[row + i][j] = 0; // Example: filling with zeros
        //     }
        // }
        return newMatrix;
    }
    public static void InsertDummyCol(int[][] arr, int row, int col, int newcol, int dummycol){
        int[][] newMatrix = new int[row][newcol];
        //Copy rows befor the dummy row
        // for (int i = 0; i < col; i++) {
        //     System.arraycopy(arr[i], 0, newMatrix[i], 0, row);
        // }
        // // Insert dummy rows
        // for (int i = 0; i < dummyrow; i++) {
        //     // Fill dummy row with zeros 
        //     for (int j = 0; j < col; j++) {
        //         newMatrix[row + i][j] = 0; // Example: filling with zeros
        //     }
        // }
    }
    public static void rowReduction(int[][] arr, int row, int col){

    }
    public static void colReduction(int[][] arr, int row, int col){

    }
}
// public static int[][] insertDummyRows(int[][] originalMatrix, int insertIndex, int numDummyRows) {
//     int originalRows = originalMatrix.length;
//     int originalCols = originalMatrix[0].length;
//     int newRows = originalRows + numDummyRows;

//     int[][] newMatrix = new int[newRows][originalCols];

//     // Copy rows before the insert index
//     for (int i = 0; i < insertIndex; i++) {
//         System.arraycopy(originalMatrix[i], 0, newMatrix[i], 0, originalCols);
//     }

//     // Insert dummy rows
//     for (int i = 0; i < numDummyRows; i++) {
//         // Fill dummy row with zeros (or any other dummy value)
//         for (int j = 0; j < originalCols; j++) {
//             newMatrix[insertIndex + i][j] = 0; // Example: filling with zeros
//         }
//     }

//     // Copy rows after the insert index
//     for (int i = insertIndex; i < originalRows; i++) {
//         System.arraycopy(originalMatrix[i], 0, newMatrix[insertIndex + numDummyRows + (i - insertIndex)], 0, originalCols);
//     }

//     return newMatrix;
// }

