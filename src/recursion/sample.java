package recursion;

import java.util.ArrayList;
import java.util.*;

public class sample {
    public static void main(String[] args) {
        int[] arr={8,1,2,3};
//        System.out.println(find6(arr,3,0));
//        find7(arr,3,0);
//        System.out.println(list);
//        System.out.println(find8(arr,3,0,new ArrayList<>()));
//        System.out.println(check("",""));
       // generate2("","abc");
       // System.out.println(generate3(new int[] {1,2,3}));
//        print(3,3," ");
//          print11(5);
         int []prices ={7,1,5,3,6,4,11};
//        System.out.println(Arrays.toString(print34(arr)));

        System.out.println(print35(arr));
    }
    static int find(int n){
        if(n/10==0){
            return n ;
        }

        return  n%10*find(n/10);

    }
    // way1
    static int sum=0;
    static void find2(int num){
        if(num==0){
            return ;
        }
        int rem=num%10;
        sum=sum*10+rem;
        find2(num/10);

    }
    //way2
    static int find3(int num){
        int digits=(int)(Math.log10(num))+1;
        return helper(num,digits);
    }
    static int helper(int num,int digits){
        if(num%10==num){
            return num;
        }
        int rem =num%10;
        return rem*(int)Math.pow(10,digits-1)+helper(num/10,digits-1);
    }
    //count zeros
    static int find4(int num,int count){
        if(num==0){
            return count;
        }
        int rem=num%10;
        if(rem==0){
            return find4(num/10,count+1);
        }
       return find4(num/10,count);
    }
    //sorted?
    static boolean find(int [] arr,int index){
        if(index==arr.length-1){
             return true;
        }
        return arr[index]<arr[index+1] && find(arr,index+1);
    }
    //linear search
    static int find6(int[] arr, int target,int index){
        if(index==arr.length){
            return -1;
        }
        if(arr[index]==target){
            return index;
        }
        return find6(arr,target,index+1);
    }
    //findAllIndex through initializing a variable list outside the function
    static ArrayList<Integer> list=new ArrayList<>();

    static void find7(int[] arr,int target,int index){
        if(index==arr.length){
            return;
        }
        if(arr[index]==target){
            list.add(index);
        }
        find7(arr,target,index+1);

    }
    // by passing a argument
    static ArrayList<Integer>  find8(int[] arr,int target,int index,ArrayList<Integer> list){
        if(index==arr.length){
            return list;
        }
        if(arr[index]==target){
            list.add(index);
        }
        return find8(arr,target,index+1,list);

    }
    // not passing through function
    static ArrayList<Integer>  find8(int[] arr,int target,int index){
        ArrayList<Integer> list=new ArrayList<>();
        if(index==arr.length){
            return list;
        }
        if(arr[index]==target){
            list.add(index);
        }
        ArrayList<Integer> answerFrom=find8(arr,target,index+1);
        list.addAll(answerFrom);
        return list;

    }
    //skip a char
    static String check(String up, String p){
        if(up.isEmpty()){
            return p;
        }
        char ch=up.charAt(0);
        if(ch=='a'){
            return check(up.substring(1),p);
        }
        return check(up.substring(1),p+ch);
    }
    // passing only one variable
    static String check2(String up){
        if(up.isEmpty()){
            return "";
        }
        char ch =up.charAt(0);
        if(ch=='a'){
            return check2(up.substring(1));
        }
        return ch+check2(up.substring(1));
    }
    //skip string
    static String skip(String up){
        if(up.isEmpty()){
            return "";
        }
        if(up.startsWith("apple")){
            return skip(up.substring(5));
        }
        return up.charAt(0)+skip(up.substring(1));
    }
    // subset
    static void generate(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return ;
        }
        char ch=up.charAt(0);
        generate(p+ch,up.substring(1));
        generate(p,up.substring(1));
    }
    static ArrayList<String> generate2(String p,String up){
        ArrayList<String>list=new ArrayList<>();
        if(up.isEmpty()){
            list.add(p);
            return list;
        }
        char ch=up.charAt(0);
        ArrayList<String> left=generate2(p+ch,up.substring(1));
        ArrayList<String> right=generate2(p,up.substring(1));
        left.addAll(right);
        return left;
    }
    // iteration
    static List<List<Integer>> generate3(int[] arr){
        List<List<Integer>> outer=new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num :arr){
            int n=outer.size();
            for (int i = 0; i <n; i++) {
                List<Integer> internal= new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }
        return outer;
    }
    static List<List<Integer>> generate4(int [] arr){
        List<List<Integer> > outer=new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num : arr){
            int n=outer.size();
            for (int i = 0; i <n; i++) {
                List<Integer> inner=new ArrayList<>(outer.get(i));
                inner.add(num);
                outer.add(inner);
            }

        }
        return outer;
    }
    // maze count paths
    static int traverse(int r,int c){
        if(r==1 || c==1){
            return 1;
        }
       int left= traverse(r-1,c);
        int right= traverse(r,c-1);
        return left+right;
    }
    static ArrayList<String> print(int r,int c,String p){
        if(r==1 && c==1){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list=new ArrayList<>();
        if(r>1){
            list.addAll(print(r-1,c,p+'D'));
        }
        if(c>1){
            list.addAll(print(r,c-1,p+'R'));
        }
        return list;

    }
    //diagonal
    static ArrayList<String> print5(int r,int c,String p){
        if(r==1 && c==1){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list=new ArrayList<>();
        if(r>1 && c>1){
            list.addAll(print5(r-1,c,p+'d'));
        }
        if(r>1){
            list.addAll(print5(r-1,c,p+'D'));
        }
        if(c>1){
            list.addAll(print5(r,c-1,p+'R'));
        }
        return list;

    }
    //
    static void print11(int n){
        for (int i = n; i>0; i--) {
            for (int j = 1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();

        }
    }
    static void print12(int n){
        for (int i = 1; i <= n; i++) { // Loop for rows
            for (int j = 1; j <= n - i; j++) { // Print spaces
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) { // Print stars
                System.out.print("*");
            }
            System.out.println(); // Move to the next line
        }

    }
    //maze backtracking
    static void maze(boolean [][] maze, int r ,int c,String p ){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(p);
            return ;
        }
        if(!maze[r][c]){
            return ;
        }
        maze[r][c]=false;
        if(r<maze.length-1){
           maze(maze,r+1,c,p+'D');
        }
        if(c<maze[0].length-1){
            maze(maze,r,c+1,p+'R');
        }
        if(r>0){
            maze(maze,r-1,c,p+'U');
        }
        if(c>0){
            maze(maze,r,c-1,p+'L');
        }
        maze[r][c]=true;

    }
    static int[] find89(int [] arr, int target){

        int [] temp=new int[]{arr.length};
        int k=0;
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]==target){
               temp[k]=i;
               k++;
            }
        }
        int[] result=new int[k];
        for (int i = 0; i <k; i++) {
            result[i]=temp[i];
        }
        return result;
    }
    // sliding window
    static int solve(int[] prices){
        int left=0;int right=0;
        int maxP=0;
        int profit=0;
        while(right<prices.length){
            if(prices[left]<prices[right]){
                profit=prices[right]-prices[left];
                maxP=Math.max(maxP,profit);
                right++;
            }else{
                left=right;
                right++;
            }
        }
        return maxP;
    }
    static int solve2(int[] arr,int k){
       int windowSum=0;
       int maxSum=0;
        for (int i = 0; i <k; i++) {
            windowSum+=arr[i];
        }
        maxSum=windowSum;
        for (int i = k; i <arr.length; i++) {
            windowSum+=arr[i]-arr[i-k];
            maxSum=Math.max(windowSum,maxSum);
        }
        return maxSum;

    }
    // print sub array
    static int print34(int[] arr,int last){
        int sum=0;
        int maxL=-1,length=-1;
        for (int i = 0; i <arr.length; i++) {
            for (int j = i; j <arr.length; j++) {
                for (int k = i; k <=j; k++) {
                    sum+=arr[k];
                    if(sum<=last){
                        length=j-i+1;
                        maxL=Math.max(maxL,length);
                    }

                }

            }
        }
        return maxL;
    }
    // print in the list format
    static List<List<Integer>> print35(int[] arr){
        List<List<Integer>> subArrays=new ArrayList<>();
        for (int i = 0; i <arr.length; i++) {
            for (int j = i; j <arr.length; j++) {
                List<Integer> subArray=new ArrayList<>();
                for (int k = i; k <=j; k++) {
                   subArray.add(arr[k]);
                }
               subArrays.add(subArray);
            }
        }
        return subArrays;
    }
    // longest sub array that computes a given sum


    static void solve3(int [] arr,int k){

    }



}
