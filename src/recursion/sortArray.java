package recursion;

public class sortArray {
    public static void main(String[] args) {
        int[] arr={1,0,3,4,5};
        System.out.println(find(arr,0));
    }
    static boolean find(int[] arr,int i){
        if(i==arr.length-1){
            return true;

        }
        return arr[i]<arr[i+1] && find(arr,i+1);

    }
}
