package NQT;

import java.util.Arrays;
import java.util.HashMap;

public class sample {
    public static void main(String[] args) {
        int[] arr={20,15,26,2,98,6};
        int[] ranks=findRank(arr);
        for (int i = 0; i <arr.length ; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        for (int i = 0; i <arr.length; i++) {
            System.out.print(ranks[i]+" ");
        }



    }
    static int[] findRank(int[] arr){
        int[] result=new int[arr.length];
        int[] future=arr.clone();
        Arrays.sort(future);
        for (int i = 0; i <arr.length; i++) {
            result[i]=findPosition(arr[i],future);
        }
        return result;
    }
    static int findPosition(int number,int[] arr){
        for (int i = 0; i <arr.length; i++) {
            if(number==arr[i]){
                return i+1;
            }
        }
        return -1;
    }
    static void choco(int[] arr){
        int nonzero=0;
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]!=0){
                arr[nonzero++]=arr[i];
            }
        }
        while(nonzero<arr.length){
            arr[nonzero++]=0;
        }
    }
    static int[] find(int [] arr){
        int uniqueIndex=0;

        for (int i = 0; i <arr.length; i++) {
            if(arr[i]!=0){
                arr[uniqueIndex++]=arr[i];
            }
        }
        while(uniqueIndex<arr.length){
            arr[uniqueIndex++]=0;
        }
        return arr;
    }
    // returning min and max in the given array
    static int[] find3(int [] arr){
        int max=arr[0];
        int min=arr[0];
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return new int[]{min,max};
    }
    // reversing an array
    static void set(int [] arr){
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
    // second largest and second smallest
    static int check(int [] arr){
        int largest=arr[0];
        int secLargest=Integer.MIN_VALUE;
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]>largest){
                secLargest=largest;
                largest=arr[i];
            }
            else if(arr[i]<largest && arr[i]>secLargest){
                secLargest=arr[i];
            }
        }
        return secLargest;
    }
    static int check2 (int [] arr){
        int smallest=arr[0];
        int secSmallest=Integer.MAX_VALUE;
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]<smallest){
                secSmallest=smallest;
                smallest=arr[i];
            }
            else if(arr[i]<secSmallest && arr[i]> smallest){
                secSmallest=arr[i];
            }
        }
        return secSmallest;
    }
    // move all the zeros in the end of array
    static void check7(int[] arr){
        int nonZero=0;
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]!=0){
                arr[nonZero++]=arr[i];
            }
        }
        while(nonZero<arr.length){
            arr[nonZero++]=0;
        }
    }
    // rotate by k positions
    static int[] check3(int[] arr, int k){
        int[] result=new int[arr.length];
        int index=0;
        for (int i = arr.length-k; i <arr.length ; i++) {
            result[index++]=arr[i];
        }
        for (int i = 0; i <arr.length-k; i++) {
            result[index++]=arr[i];
        }
        return result;
    }
    // finding  missing elements
    static int find5(int [] arr){
        int index=0;
        while(index<arr.length){
            int correct=arr[index]-1;
            if( arr[index]<arr.length&&arr[index]!=arr[correct]){
                int temp=arr[correct];
                arr[correct]=arr[index];
                arr[index]=temp;
            }
            else{
                index++;
            }


        }
        for (int i = 0; i <arr.length ; i++) {
            if(arr[i]!=i+1){
                return i+1;
            }
        }
        return arr.length+1;
    }
    //sub array with max sum
    static int[] find7(int [] arr,int k){
        int maxSum=0;
        for (int i = 0; i <k; i++) {
            maxSum+=arr[i];
        }
        int currentSum=maxSum;
        int startIndex=0;
        for (int i = k; i <arr.length; i++) {
            currentSum+=arr[i]-arr[i-k];
            if(currentSum>maxSum){
                maxSum=currentSum;
                startIndex=i-k+1;
            }
        }
        int[] res=new int[k];
        for (int i =0; i <k; i++) {
            res[i]=arr[startIndex+i];
        }
        return res;
    }
    // frequencies
    static void set3(int [] arr){
        int[] freq=new int[256];
        for(int num : arr){
            freq[num]++;
        }
        for (int i = 0; i <256; i++) {
            if(freq[i]>0){
                System.out.println(i+"  "+freq[i]);
            }
        }
    }
    static int set4(int [] arr){
        int[] freq=new int[256];
        for(int num : arr){
            freq[num]++;
        }
        int max=0;
        for (int i = 0; i <256; i++) {
            if(freq[i]>max){
                max=freq[i];
                //System.out.println(i+"  "+freq[i]);
            }
        }
        return max;
    }
    // array question
//    import java.util.*;
//    public class Main{
//        public static void main (String [] args){
//            Scanner in=new Scanner(System.in);
//            int n=in.nextInt();
//            int[] arr=new int[n];
//            int count=1;
//            for(int i=0;i<n;i++){
//                arr[i]=in.nextInt();
//            }
//            for(int i=1;i<n;i++){
//                if(arr[i]>arr[i-1]){
//                    count++;
//                }
//            }
//            System.out.print(count);
//        }
//    }
 // 2   parking lot question
//    import java.util.*;
//    public class Main{
//        public static void main (String [] args){
//            Scanner in=new Scanner(System.in);
//            int rows=in.nextInt();
//            int col=in.nextInt();
//            int[][] arr=new int[rows][col];
//            for(int i=0;i<rows;i++){
//                for(int j=0;j<arr[i].length;j++){
//                    arr[i][j]=in.nextInt();
//                }
//            }
//            int max=0,index=0,count=0;
//            for(int i=0;i<rows;i++){
//                count=0;
//                for(int j=0;j<col;j++){
//                    count+=arr[i][j];
//                }
//                if(count>max){
//                    max=count;
//                    index=i;
//                }
//            }
//            System.out.println(index+1);
//
//        }
 //   }
//    import java.util.*;
//    public class Main{
//        public static void main (String [] args){
//            Scanner in=new Scanner(System.in);
//            int num=in.nextInt();
//            int k=in.nextInt();
//            ArrayList<Integer> list= new ArrayList<>();
//
//
//            for(int i=1;i<=num;i++){
//                if(num%i==0){
//                    list.add(i);
//                }
//            }
//
//
//            int ans=list.size()-k;
//            if(ans>0){
//                System.out.println(list.get(ans));
    // list can be accessed like this
//            }
//
//            System.out.println(1);
//
//
//        }
//    }
//    import java.util.*;
//    public class Main{
//        public static void main (String [] args){
//            Scanner in=new Scanner(System.in);
//            int num=in.nextInt();
//            String ans=find(num,"");
//            int digits=ans.length();
//            int real=0;
//            int i=0;
//
//
//
//
//            while(i<ans.length()){
//                int place=ans.charAt(i)-'0';
//                int multiplier=(int)Math.pow(2,digits-i-1);
//                if(place==0){
//                    real+=multiplier;
//                }
//
//                i++;
//            }
//
//
//            System.out.println(real);
//
//        }
//
//
//        static String  find(int num,String gen){
//            if(num==0 && gen.isEmpty()){
//                return "0";
//            }
//            if(num==0){
//                return gen;
//            }
//            return find(num/2,num%2+gen);
//
//        }
 //   }
    //int decimal = Integer.parseInt(binary, 2);
    // int binary=Integer.toBinaryString(num);

 //    top guests on the boat;
//   import java.util.*;
//    public class Main{
//        public static void main (String [] args){
//            Scanner in=new Scanner(System.in);
//            int N=in.nextInt();
//            int[]arr=new int[N];
//            int[]arr1=new int[N];
//            for(int i=0;i<N;i++){
//                arr[i]=in.nextInt();
//            }
//            for(int i=0;i<N;i++){
//                arr1[i]=in.nextInt();
//            }
//
//            int max=0,current=0;
//            for(int i=0;i<N;i++){
//                current+=arr[i]-arr1[i];
//                if(current>max){
//                    max=current;
//                }
//
//            }
//
//            System.out.println(max);
//
//        }
//
//
//
//    }


    // trainee question
    // You are using Java
//import java.util.*;
//    public class Main{
//        public static void main(String [] args){
//            Scanner in=new Scanner(System.in);
//            int[][] arr=new int[3][3];
//            int max=0;
//            for(int i=0;i<3;i++){
//                for(int j=0;j<3;j++){
//                    arr[i][j]=in.nextInt();
//                    if(arr[i][j]<=1 || arr[i][j]>=100){
//                        arr[i][j]=0;
//                    }
//                }
//            }
//            int [] avg=new int [3];
//            for(int i=0;i<3;i++){
//                for(int j=0;j<3;j++){
//                    avg[i]+=arr[j][i];
//                }
//                avg[i]=avg[i]/3;
//            }
//            for(int i=0;i<3;i++){
//                if(avg[i]>max){
//                    max=avg[i];
//                }
//            }
//            for(int i=0;i<3;i++){
//                if(avg[i]==max){
//                    System.out.println(i+1);
//                }
//                if(avg[i]<70){
//                    System.out.print("Invalid");
//                }
//            }
//        }
//    }




    static void find45(int[][] arr){
        int [] avg=new int[3];
        int max=0;
        for (int i = 0; i <3; i++) {
            for (int j = 0; j <3; j++) {
                avg[i]+=arr[j][i];
            }
            avg[i]=avg[i]/3;
        }
        for (int i = 0; i <3 ; i++) {
            if(avg[i]>max){
                max=avg[i];
            }
        }
        for (int i = 0; i <3; i++) {
            if(avg[i]==max){
                System.out.println(i+1);
            }
            if(avg[i]<70){
                System.out.println("invalid");
            }
        }
    }
static void find18(int weight){
        if(weight>7000){
            System.out.println("invalid");
        }
        if(weight<=2000){
            System.out.println(25);
        }
        if(weight<=4000 && weight >2000){
            System.out.println(35);
        }
        if(weight>4000 && weight<=7000){
            System.out.println(45);
        }
}
// displaying the after letters including the spaces.

static void display(String words){
        StringBuilder result=new StringBuilder();
        for(char ch :words.toCharArray()){
            if(Character.isLetter(ch)){
                if(ch=='z'){
                    result.append('a');
                }else{
                    result.append((char)(ch+1));
                }
            }
            else{
                result.append(ch);
            }
        }
    System.out.println(result.toString());
}
//import java.util.Scanner;
//
//    public class Main {
//        public static void main(String[] args) {
//            Scanner scanner = new Scanner(System.in);
//            System.out.println("Enter comma-separated values:");
//
//            // Read the entire line of input
//            String input = scanner.nextLine();
//
//            // Split the input string by commas
//            String[] values = input.split(",");
//
//            // Iterate over the values and process them as needed
//            for (String value : values) {
//                // Trim leading/trailing whitespace and parse the integer value
//                int number = Integer.parseInt(value.trim());
//                System.out.println("Processed value: " + number);
//            }
//
//            scanner.close();
//        }
//    }
    // You are using Java
//import java.util.*;
//    public class Main{
//        public static void main(String [] args){
//
//            Scanner in = new Scanner(System.in);
//
//            // Main Menu Categories
//            char[] categories = {'c', 't', 's', 'b'};
//            String[][] menuItems = {
//                    {"Espresso Coffee", "Cappuccino Coffee", "Latte Coffee"},  // Coffee
//                    {"Plain Tea", "Assam Tea", "Ginger Tea", "Cardamom Tea", "Masala Tea",
//                            "Lemon Tea", "Green Tea", "Organic Darjeeling Tea"},      // Tea
//                    {"Hot and Sour Soup", "Veg Corn Soup", "Tomato Soup", "Spicy Tomato Soup"}, // Soups
//                    {"Hot Chocolate Drink", "Badam Drink", "Badam-Pista Drink"} // Beverages
//            };
//
//
//            char mainMenu=in.next().charAt(0);
//            int subMenu=in.nextInt();
//            int category=-1;
//            for(int i=0;i<categories.length;i++){
//                if(categories[i]==mainMenu){
//                    category=i;
//                    break;
//                }
//            }
//            if(category==-1||subMenu<1 ||subMenu>menuItems[category].length){
//                System.out.println("Invalid");
//            }
//            else{
//                System.out.println("welcome enjoy"+menuItems[category][subMenu-1]);
//            }
//        }
//    }



//    // You input less than given use while condition in.hasNextLine();
//import java.util.*;
//    public class Main{
//        public static void main(String [] args){
//
//            Scanner in = new Scanner(System.in);
//            int count=0,revenue=0;
//            while(count<20 && in.hasNextLine()){
//                String input=in.nextLine();
//                if(input.isEmpty()){
//                    break;
//                }
//                int age=Integer.parseInt(input);
//                if(age<=0|| age>120){
//                    System.out.println("Invalid");
//                }
//                if (age <= 17) {
//                    revenue += 200;
//                } else if (age < 40) {
//                    revenue += 400;
//                } else {
//                    revenue += 300;
//                }
//
//                count++;
//            }
//            System.out.println(Integer.toBinaryString(count));
//            System.out.println(Integer.parseInt(count,2));
//
//            System.out.println(revenue);
//        }
//    }



      static void find54(int num){
          for (int i = 2; i <num; i++) {
              if(isPrime(i)){
                  System.out.print(i+" ");
              }
          }
      }
      static boolean isPrime(int num){
          for (int i=2;i*i<=num;i++){
              if(num%i==0){
                  return false;
              }
          }
          return true;
      }
      static int find56(int[] arr){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num: arr){
            map.put(num,map.getOrDefault(num,0)+1);
            if(map.get(num)==1){
                return num;
            }
        }
        return -1;

      }
      // union of two arrays
    static int[] check3(int[] arr1,int [] arr2){
        int[] temp =new int[arr1.length+arr2.length];
        int j=0;
        for (int k : arr1) {
            temp[j++] = k;
        }
        for(int l :arr2){
            temp[j++]=l;
        }
        Arrays.sort(temp);
        int[]result=new int[temp.length];
        int index=0;
        for (int i = 1; i <temp.length ; i++) {
            if(temp[i]!=temp[index]){

                temp[++index]=temp[i];
            }
        }
        for (int i = 0; i <index+1; i++) {
            result[i]=temp[i];
        }
        return result;
    }
  static int[] find7(int[] arr){
        int unique=0;
      for (int i = 1; i <arr.length ; i++) {
          if(arr[i]!=arr[unique]){
              arr[++unique]=arr[i];
          }
      }
      return Arrays.copyOf(arr,unique+1);
  }
  static int[] find8(int[] arr1,int[]arr2){
        int[] temp=new int[arr1.length+arr2.length];
        int index=0;
      for (int i = 0; i <arr1.length ; i++) {
          for (int j = 0; j <arr2.length; j++) {
              if(arr1[i]==arr2[j]){
                  temp[index++]=arr1[i];
              }
          }

      }
      Arrays.sort(temp);
      int unique=0;
      for (int i = 1; i <temp.length ; i++) {
          if(temp[i]!=temp[unique]){
              temp[++unique]=temp[i];
          }
      }
      return Arrays.copyOf(temp,unique+1);
  }
  // returning equilibrium index the sum of left is equal to some of the right if not return -1;
    static int find78(int[] arr){
        int leftSum=0;
        int totalSum=0;
        for(int num: arr){
            totalSum+=num;
        }
        for (int i = 0; i <arr.length ; i++) {
            totalSum-=arr[i];
            if(leftSum==totalSum){
                return i;
            }
            leftSum+=arr[i];
        }

        return -1;
    }
   static void  find89(int [] arr){
        int[] next=arr.clone();
        Arrays.sort(next);
        int[] res=new int[arr.length];
       for (int i = 0; i <arr.length; i++) {
           res[i]=check4(next,arr[i]);
       }
       for (int i = 0; i <arr.length ; i++) {
           System.out.print(arr[i]+" ");
       }
       System.out.println();
       for (int i = 0; i <arr.length; i++) {
           System.out.print(res[i]+" ");
       }
       System.out.println();
   }
   static int check4(int[] next, int number){
       for (int i = 0; i <next.length; i++) {
           if(number==next[i]){
               return i+1;
           }
       }
       return -1;
   }
   static int find05(int range,int limit){
        int sum=0;
        while(range<=limit){
            sum+=range;
            range++;
        }
        return sum;
   }


}
