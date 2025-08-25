package concept;

public class mergeSortedArrays {
    public static void main(String[] args) {

    }
    static int[] find(int[] arr1,int[] arr2){
        int[] merged=new int[arr1.length+arr2.length];
        int k=0,i=0,j=0;
        while(i< arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                merged[k]=arr1[i];

                i++;
            }else{
                merged[k]=arr2[j];
                j++;

            }
            k++;
        }
        while(i<arr1.length){
            merged[k]=arr1[i];
            k++;
            i++;
        }
        while(j<arr2.length){
            merged[k]=arr2[j];
            k++;
            j++;
        }

        return merged;
    }
}
