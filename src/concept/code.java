package concept;

public class code {
    public static void main(String[] args) {
        System.out.println(find(8,0,0));

    }
    static int find(int num,int sum,int ans){
//        if(sum>num){
//            return 0;
//        }

        if(sum==num){
            return 1;
        }
        int count1;
        int count2;

        if(sum<num){
            count1=find(num,sum+1,ans);
            count2=find(num,sum+2,ans);

            ans=count1+count2;

        }


        return ans;

    }
}
