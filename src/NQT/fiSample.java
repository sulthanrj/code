package NQT;

import java.util.*;

public class fiSample {
    public static void main(String[] args) {
//        int[] arr={4,0,5,1,2,3,0,9};
//        int[] copied=Arrays.copyOf(arr,arr.length);
//        modify(arr);

//        List<Integer> list=new ArrayList<>();
//        list.add(90);
//        list.add(45);
//        System.out.println(list.get(1));
//        Collections.sort(list);
//        list.remove(1);
//        System.out.println(list);
//        System.out.println(list.contains(44));
//        System.out.println(Arrays.toString(arr));
//        int[][] array= new int[3][3];
//        int[] arr1=new int[9];
//        int index=0;
//        for (int i = 0; i <3 ; i++) {
//            for (int j = 0; j <3; j++) {
//                array[i][j]=in.nextInt();
//                arr1[index++]=array[i][j];
//            }
//
//        }
        //      fibonacci(8);
        //      findNum("1010");
        //    System.out.println(convertToWords(3433));
//        int limit=27;
//        for(int i=1;i<=27;i++){
//            if(findPalindrome(i)){
//                System.out.print(i+" ");
//            }
//        }
        //       print(36);
        //       printPrimeFactors(36);
        int[] arr = {5, 3, 8, 4, 2};
//        for (int i = 0; i <arr.length; i++) {
//            System.out.print(arr[i]);
//            if(i<arr.length-1){
//                System.out.print(",");
//            }
//        }
        // print(arr);

        int num = 10;
        for (int i = 0; i < num; i++) {
            System.out.print(printFibonacci((i)) + " ");
        }


    }

    // find the first non-repeating character
    static void find3(String s) {
        for (int i = 0; i < s.length(); i++) {
            boolean unique = true;
            for (int j = 0; j < s.length(); j++) {
                if (i != j && s.charAt(i) == s.charAt(j)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                System.out.println(s.charAt(i));
                return;
            }

        }
        System.out.println(" not found ");

    }
    // or

    // fibonacci using recursion
    static int printFibonacci(int num) {
        if (num == 0 || num == 1) {
            return num;
        }
        return printFibonacci(num - 1) + printFibonacci(num - 2);
    }

    // reverse a strings without changing the order
    static String check7(String s) {
        String[] words = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
        }
        return sb.toString();
    }

    // bubble pass
    static void printBubble(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 1; j < arr.length - i; j++) {
                if (arr[j] < arr[j - 1]) {
                    swap(arr, j, j - 1);
                }
            }
            System.out.println("Pass " + (i + 1) + ": " + Arrays.toString(arr));
        }
    }

    // find missing positive number
    static int findPositive(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i] - 1;
            if (arr[i] < arr.length && arr[i] != arr[correct]) {
                swap(arr, i, correct);
            }
            i++;
        }
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] != j + 1) {
                return j + 1;
            }
        }
        return arr.length;
    }

    static boolean check(String s) {
        StringBuilder sb = new StringBuilder(s).reverse();
        return s.equals(sb.toString());
    }

    // zeros to the last
    static void modify(int[] arr) {
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[index++] = arr[i];
            }
        }
        while (index < arr.length) {
            arr[index++] = 0;
        }
    }

    // sundays in a given date
    static int find(String day, int time) {
        String[] days = {"sun", "mon", "tue", "wen", "thus", "fri", "sat"};
        int start = -1;
        for (int i = 0; i < days.length; i++) {
            if (day.equals(days[i])) {
                start = i;
                break;
            }
        }
        int firstSunday = (7 - start) % 7;
        int count = 0;
        for (int i = firstSunday; i < time; i += 7) {
            count++;
        }
        return count;
    }

    //sum of the elements which prior is greater
    static int findSum(int[] arr) {
        int sum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[i - 1]) {
                sum += arr[i];
            }
        }
        return sum;
    }

    // product of digits
    static int find2(int num) {
        int product = 1;
        while (num > 0) {
            product *= num % 10;
            num /= 10;
        }
        return product;
    }
    // big integer usage
//    import java.math.BigInteger;
//import java.util.*;

    //    {
//        public static BigInteger fact(int number)
//        {
//            BigInteger res= BigInteger.ONE;
//            for (int i = number; i > 0; i--)
//                res = res.multiply(BigInteger.valueOf(i));
//            return res;
//        }
//        public static void main(String[] args)
//        {
//            Scanner sc=new Scanner(System.in);
//            int n=sc.nextInt();
//            BigInteger res=fact(n-1);
//            System.out.println(res.multiply(BigInteger.valueOf(2)));
//        }
//    }
    static int modify2(int num, int times) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        sum = sum * times;
        int res = 0;
        while (sum > 0) {
            res += sum % 10;
            sum /= 10;
            if (sum == 0 && res > 9) {
                sum = res;
                res = 0;
            }

        }
        return res;
    }

    // equilibrium index
    static int fetch(int[] arr) {
        int rightSum = 0;
        int leftSum = 0;
        for (int j : arr) {
            rightSum += j;
        }
        for (int i = 0; i < arr.length; i++) {
            rightSum -= arr[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += arr[i];
        }
        return -1;
    }

    // checking element in 2d array
    static int[] find3(int[][] arr, int target) {
        int r = 0;
        int col = arr.length - 1;
        while (r < arr.length && col >= 0) {
            if (arr[r][col] == target) {
                return new int[]{r, col};
            }
            if (arr[r][col] < target) {
                r++;
            } else {
                col--;
            }
        }
        return new int[]{-1, -1};
    }

    //   import java.util.Scanner;
//import java.util.Arrays;
//
//    public class MatrixInput {
//        public static void main(String[] args) {
//            Scanner in = new Scanner(System.in);
//
//            // Taking input for row and column size
//            int row = in.nextInt();
//            int col = in.nextInt();
//            int[][] arr = new int[row][col];
//
//            // Taking input for the matrix
//            for (int i = 0; i < row; i++) {
//                for (int j = 0; j < col; j++) {
//                    arr[i][j] = in.nextInt(); // ✅ Correct index
//                }
//            }
//
//            // Printing the matrix properly
//            System.out.println("Matrix:");
//            for (int i = 0; i < row; i++) {
//                System.out.println(Arrays.toString(arr[i])); // ✅ Correct output format
//            }
//
//            in.close();
//        }
    //   }
    static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    static void fibonacci(int num) {
        int previous = 0, current = 1;
        System.out.print(previous + " " + current + " ");
        int temp;
        while ((temp = previous + current) <= num) {
            System.out.print(temp + " ");
            previous = current;
            current = temp;
        }

    }

    //convert binary to decimal
    static void findNum(String binary) {
        int num = Integer.parseInt(binary, 2);
        String octal = Integer.toOctalString(num);
        System.out.println(octal);

        System.out.println(num);
        String converted = Integer.toBinaryString(num);
        System.out.println(converted);
    }

    static String convertToWords(int num) {
        String[] ones = {
                "", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten",
                "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"
        };

        String[] tens = {
                "", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"
        };
        StringBuilder word = new StringBuilder();
        if (num == 0) {
            return " zero";

        }
        if (num >= 1000) {
            word.append(ones[num / 1000]).append("thousand").append(" ");
            num %= 1000;
        }
        if (num >= 100) {
            word.append(ones[num / 100]).append("hundred");
            num %= 100;
        }
        if (num >= 20) {
            word.append(tens[num / 10]).append(" ");
            num %= 10;
        }
        if (num > 0) {
            word.append(ones[num]).append(" ");
        }

        return word.toString();
    }

    static void palindrome(int num) {
        int reverse = 0;
        int original = num;
        while (num > 0) {
            reverse = reverse * 10 + num % 10;
            num /= 10;
        }
        if (reverse == original) {
            System.out.println("palindrome");

        } else {
            System.out.println("no");
        }

    }

    // find all palindrome till the limit
    static boolean findPalindrome(int num) {
        int reverse = 0;
        int original = num;
        while (num > 0) {
            reverse = reverse * 10 + num % 10;
            num /= 10;
        }
        if (reverse == original) {
            return true;

        }
        return false;

    }

    // if prime or not
    static boolean isPrime(int num) {
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    // armstrong number
    static boolean isArmstrong(int num) {
        int original = num;
        int sum = 0;
        int digits = (int) Math.log10(num) + 1;
        while (original > 0) {
            int digit = original % 10;
            sum += (int) Math.pow(digit, digits);
            original /= 10;
        }
        return sum == num;
    }

    // perfect number optimization run till num/2;
    static boolean perfect(int num) {
        int sum = 0;
        for (int i = 1; i <= num / 2; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }
        return sum == num;
    }
    // leap year check

    static boolean check(int num) {
        if (num % 4 == 0) {
            if (num % 100 == 0) {
                return num % 400 == 0;
            } else {
                return true;
            }
        }
        return false;
    }

    // min and max in a digit
    static int[] find4(int num){
        int max=Integer.MIN_VALUE,min=Integer.MAX_VALUE;
        while(num>0){
            int digit=num%10;
            max=Math.max(max,digit);
            min=Math.min(min,digit);
            num/=10;
        }
        return new int[]{max,min};
    }
    // factors of a number
    static void findFactors(int num){
        for (int i = 1; i*i <=num ; i++) {
            if(num%i==0){
                System.out.print(i+",");
                if(i!=num/i){
                    System.out.print(num/i+"");
                }
            }
        }
    }
    static void print(int num){
        for (int i = 1; i <num ; i++) {
            if(num%i==0){

                System.out.print(i+",");

            }
        }
        System.out.print(num);
    }
    // prime factors
    static void printPrimeFactors(int num){
        for (int i =2; i*i<=num; i++) {
            if(isPrime(i)&&isFactor(i,num)){
                System.out.print(i+", ");
            }
        }
    }
    static boolean isFactor(int i, int num){
         return num%i==0;
    }
//     for (int i = 0; i < factors.size(); i++) {
//        System.out.print(factors.get(i));
//        if (i < factors.size() - 1) { // Print comma only if not the last element
//            System.out.print(", ");
//        }
//    }
// GCD of two numbers the logic the gcd is always less than thee min of the given two numbers and also larger


    static int findGcd(int num1,int num2){
        int i=1,gcd=0;
        while(i<=Math.min(num1,num2)){
            if(num1%i==0 && num2%i==0){
                gcd=i;
            }
            i++;
        }
        return gcd;
    }
    //optimized
    static int GCD(int num1,int num2){
        while(num2!=0){
            int temp=num2;
            num2=num1%num2;
            num1=temp;
        }
        return num1;
    }
    // bubble sort
    static void bubbleSort(int [] arr){
        for (int i = 0; i <arr.length; i++) {
            for (int j = 1; j <=arr.length-i-1; j++) {
                if(arr[j]<arr[j-1]){
                    swap(arr,j,j-1);
                }
            }
        }
    }
    static void swap(int[] arr,int index1,int index2){
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
    }
    // selection sort
    static void selectionSort(int []arr){
        for (int i = 0; i <arr.length; i++) {

            int lastIndex=arr.length-1-i;
            int maxIndex=getMax(arr,0,lastIndex);
            swap(arr,maxIndex,lastIndex);
        }
    }
    static int getMax(int[] arr,int start,int last){
        int max=start;
        for (int i = start; i <=last ; i++) {
            if(arr[i]>arr[max]){
                max=i;
            }
        }
        return max;
    }
    // insertion sort
    static void insertionSort(int[] arr){
        for (int i = 0; i <=arr.length-2 ; i++) {
            for (int j = i+1; j>0; j--) {
                if(arr[j]<arr[j-1]){
                    swap(arr,j,j-1);
                }
            }
        }
    }
    // cyclic sort
    static void cyclicSort(int[] arr){
        int i=0;
        while(i<arr.length){
             int correct=arr[i]-1;
             if(arr[i]!=arr[correct]){
                 swap(arr,i,correct);
             }else{
                 i++;
             }

        }
    }
    static int findMax(String s){
        int left=0,Max=0;
        Set<Character> map=new HashSet<>();
        for (int right = 0; right <s.length() ; right++) {
            while(map.contains(s.charAt(right))){
                map.remove(s.charAt(left));
                left++;
            }
            map.add(s.charAt(right));
            Max=Math.max(Max,right-left+1);
        }
        return Max;
    }
    // max sub array
    static int[] findMaxSub(int[] arr, int k){
        int maxSum=0,currentSum=0,startIndex=0;
        for (int i = 0; i <k; i++) {
            maxSum+=arr[i];
        }
        currentSum=maxSum;
        for (int i = k; i <arr.length; i++) {
            currentSum+=arr[i]-arr[i-k];
            if(currentSum>maxSum){
                maxSum=currentSum;
                startIndex=i-k+1;
            }
        }
        int[] res=new int[k];
        for (int i = 0; i <k ; i++) {
            res[i]=arr[startIndex+i];
        }
        return res;
    }
    // absolute difference of matrix diagonals
    static int findAbs(int[][] arr){
        int primary=0,secondary=0;
        for (int i = 0; i <arr.length; i++) {
            primary+=arr[i][i];
            secondary+=arr[i][arr.length-1-i];
        }
        return Math.abs(primary-secondary);
    }
    // frequency counter
    static void frequency(int[] arr){
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int num: arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int num: map.keySet()){
            System.out.println(num+"  "+map.get(num));
        }
    }
    static void print(int[] arr){
        int[] freq=new int[256];
        for(int num: arr){
            freq[num]++;
        }
        for (int i = 0; i <256 ; i++) {
            if(freq[i]>0){
                System.out.println(i+" "+freq[i]);
            }
        }
    }
    // remove duplicates
    static int[] removeDup(int[] arr){
        Set<Integer> map=new HashSet<>();
        for(int num: arr){
            map.add(num);
        }
        int [] res=new int[map.size()];
        int i=0;
        for(int num : map){
            res[i++]=num;
        }
        return res;
    }
    static void findUnique(int[] arr){
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num: arr){
            map.put(num,map.getOrDefault(num,0)+1);

        }
        for(int num : arr){
            if(map.get(num)==1){
                System.out.println(num);
            }
        }


    }
   static boolean isPalindrome(String s){

        StringBuilder one=new StringBuilder(s).reverse();
        return s.equals(one.toString());
   }
   // replace vowels
    static String replace(String s){
        String res=s.replaceAll("[AEIOUaeiou]","");
        return res;
    }
    static boolean findAnagram(String s,String p){
       char[] one=s.toCharArray();
        char[] two=s.toCharArray();
        Arrays.sort(one);
        Arrays.sort(two);

       return Arrays.equals(one,two);
    }
    // non repeating
    static void findChar(String s){
       char[] arr= s.toCharArray();
       HashMap<Character,Integer> map=new HashMap<>();
       for(char ch: arr){
           map.put(ch,map.getOrDefault(ch,0)+1);
       }
       for(char ch: map.keySet()){
           if(map.get(ch)==1){
               System.out.println(ch);
           }
       }

    }
    // first non repeating-
    static void find4(String s){
        for (int i = 0; i <s.length() ; i++) {
            boolean unique=true;
            for (int j = 0; j <s.length(); j++) {
                if(i!=j&& s.charAt(i)==s.charAt(j)){
                    unique=false;
                    break;
                }
            }
            if(unique){
                System.out.println(s.charAt(i));
                return ;
            }
        }
        System.out.println("no");
    }

}
