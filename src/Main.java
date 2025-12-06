/**
 * @author josephtaddeo
 */

import java.util.Scanner;

import static java.lang.Math.random;
//For proper encryption: at least one vertical and horizontal shift, avoid patterns and mix even/odd numbers
public class Main {
    public static void main(String[] args) {
        int SIZE = 100;
        char[][] matrix = new char[SIZE][SIZE];
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Line of Plaintext: ");
        String plaintext = input.nextLine();
        System.out.println("Enter '1' for UPPERCASE Protection. Keep undercase for testing");
        if(input.nextInt() == 1){
            plaintext = plaintext.toUpperCase();
        }
        char[] ptextArray = plaintext.toCharArray();
        //Fill until Matrix full
        int k = 0;
        for(int i = 0; i < SIZE; i++) {
            for(int j = 0; j < SIZE; j++) {
                if(k < ptextArray.length){
                    matrix[i][j] = ptextArray[k];
                    k++;
                }else{
                    matrix[i][j] = (char)((int)((Math.random()*26)+65));
                }
            }
        }
        System.out.println("Pre-Encrypted Array:");
        for(int i = 0; i < SIZE; i++){
            for(int j = 0; j < SIZE; j++){
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
        System.out.println("Enter Key to Encrypt");
        System.out.println("# of Left Shifts: ");
        int left = input.nextInt();
        System.out.println("# of Right Shifts: ");
        int right = input.nextInt();
        System.out.println("# of Up Shifts: ");
        int up = input.nextInt();
        System.out.println("# of Down Shifts: ");
        int down = input.nextInt();
        input.nextLine();
        System.out.println("Enter Shift Order: \nLeft(0)    Right(1)    Up(2)   Down(3)\nE.x 203102031");
        String order = input.nextLine();
        int[] orderArray = new int[order.length()];
        for(int i = 0; i < order.length(); i++){
            orderArray[i] = Character.getNumericValue(order.charAt(i));
        }

        matrix = encryptArray(matrix,left,right,up,down,orderArray,SIZE);
        System.out.println("Encrypted Array:");
        for(int i = 0; i < SIZE; i++){
            for(int j = 0; j < SIZE; j++){
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
        System.out.println("Beginning Decryption using inverse order and shifts: ");
        int[] reverseOrderArray = new int[orderArray.length];
        int l = 0;
        for(int i = orderArray.length-1; i >= 0; i--){
            switch(orderArray[i]){
                case 0:
                    reverseOrderArray[l] = 1;
                    break;
                case 1:
                    reverseOrderArray[l] = 0;
                    break;
                case 2:
                    reverseOrderArray[l] = 3;
                    break;
                case 3:
                    reverseOrderArray[l] = 2;
                    break;
            }
            l++;
        }
        matrix = decrypt(matrix,left,right,up,down,reverseOrderArray,SIZE); //Passing reverse Order and same shift numbers
        System.out.println("Decrypted Array");
        for(int i = 0; i < SIZE; i++){
            for(int j = 0; j < SIZE; j++){
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
    }
    public static char[][] encryptArray(char[][] matrix,int left,int right, int up, int down,int[] order,int SIZE){
        for(int i = 0; i < SIZE;i++) {
            for(int j = 0; j < SIZE; j++) {
                int orders = 0;
                while (orders < order.length) {
                    switch (order[orders]) {
                        case 0:
                            matrix = leftShift(matrix,i,j,left,SIZE);
                            break;
                        case 1:
                            matrix = rightShift(matrix,i,j,right,SIZE);
                            break;
                        case 2:
                            matrix = upShift(matrix,i,j,up,SIZE);
                            break;
                        case 3:
                            matrix = downShift(matrix,i,j,down,SIZE);
                            break;
                    }
                    orders++;
                }
            }
        }
        return matrix;
    }

    public static char[][] leftShift(char[][] matrix,int row,int column,int shiftSize,int SIZE){
        char[] tmp = new char[shiftSize];
        for(int j = 0; j < shiftSize; j++){
            tmp[j] = matrix[row][j];
        }

        for(int j = 0;j < SIZE-shiftSize;j++ ){
            matrix[row][j] = matrix[row][j+shiftSize];
        }
        int k = 0;
        for(int j = SIZE-shiftSize;j < SIZE; j++){
            matrix[row][j] = tmp[k];
            k++;
        }
        return matrix;
    }
    public static char[][] rightShift(char[][] matrix,int row, int column,int shiftSize,int SIZE){
        char[] tmp = new char[shiftSize];
        char[] tmp2 = new char[SIZE-shiftSize];
        for(int j = 0; j < shiftSize; j++){
            tmp[j] = matrix[row][SIZE-shiftSize+j];
        }
        for(int j = 0; j < SIZE-shiftSize;j++){
            tmp2[j] = matrix[row][j];
        }
        for(int j = 0;j < shiftSize;j++ ){
            matrix[row][j] = tmp[j];
        }
        int k = 0;
        for(int j = shiftSize; j < SIZE; j++){
            matrix[row][j] = tmp2[k];
            k++;
        }
        return matrix;
    }
    public static char[][] upShift(char[][] matrix,int row, int column,int shiftSize,int SIZE){
        char[] tmp = new char[shiftSize];
        for(int j = 0; j < shiftSize; j++){
            tmp[j] = matrix[j][column];
        }

        for(int j = 0;j < SIZE-shiftSize;j++ ){
            matrix[j][column] = matrix[j+shiftSize][column];
        }
        int k = 0;
        for(int j = SIZE-shiftSize;j < SIZE; j++){
            matrix[j][column] = tmp[k];
            k++;
        }
        return matrix;
    }
    public static char[][] downShift(char[][] matrix,int row, int column,int shiftSize,int SIZE){
        char[] tmp = new char[shiftSize];
        char[] tmp2 = new char[SIZE-shiftSize];
        for(int j = 0; j < shiftSize; j++){
            tmp[j] = matrix[SIZE-shiftSize+j][column];
        }
        for(int j = 0; j < SIZE-shiftSize;j++){
            tmp2[j] = matrix[j][column];
        }
        for(int j = 0;j < shiftSize;j++ ){
            matrix[j][column] = tmp[j];
        }
        int k = 0;
        for(int j = shiftSize; j < SIZE; j++){
            matrix[j][column] = tmp2[k];
            k++;
        }
        return matrix;
    }
    public static char[][] decrypt(char[][] matrix,int left,int right, int up, int down,int[] order,int SIZE){
        for(int i = SIZE-1; i >= 0;i--) {  //Starting from the end of the array back to the beginnning
            for(int j = SIZE-1; j >= 0; j--) {
                int orders = 0;
                while (orders < order.length) { //Swapped shift values from left/right up/down
                    switch (order[orders]) {
                        case 0:
                            matrix = leftShift(matrix,i,j,right,SIZE);
                            break;
                        case 1:
                            matrix = rightShift(matrix,i,j,left,SIZE);
                            break;
                        case 2:
                            matrix = upShift(matrix,i,j,down,SIZE);
                            break;
                        case 3:
                            matrix = downShift(matrix,i,j,up,SIZE);
                            break;
                    }
                    orders++;
                }
            }
        }
        return matrix;
    }

}