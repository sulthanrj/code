package Sorting;

public class pattern {
    public static void main(String[] args) {
        pattern1(5);
        pattern3(5);
    }
    static void pattern1(int num){
        for (int row = 0; row <num-1; row++) {
            for (int col =0;col<num-1-row; col++) {
                System.out.print("*");

            }
            System.out.println();

        }
    }
    static void pattern2(int num){
        for (int row = 0; row <num-1; row++) {
            for (int col =num-1; col>row ; col--) {
                System.out.print("*");

            }
            System.out.println();

        }
    }
    static void pattern3(int num){
        for (int row = 1; row <num; row++) {
            for (int col = 1; col <=row; col++) {
                System.out.print(col);

            }
            System.out.println();

        }
    }
}
