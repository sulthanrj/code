package Maze;

import java.util.ArrayList;

public class countPath {
    public static void main(String[] args) {
        //printPath(3,3,"");
        System.out.println(pathRet("",3,3));

    }
      static int find(int r,int c){
        if(r==1 || c==1){
            return 1;
        }
        int down=find(r-1,c);
        int right=find(r,c-1);
        return down+right;
    }
    static void printPath(int r,int c,String p){
        if(r==1 && c==1){
            System.out.println(p);
            return;
        }
        if(r>1){
            printPath(r-1,c,p+"D");

        }
        if(c>1){
            printPath(r,c-1,p+"R");

        }

    }
    static ArrayList<String> pathRet(String p, int r, int c) {
        if (r == 1 && c == 1) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list = new ArrayList<>();

        if (r > 1) {
            list.addAll(pathRet(p + 'D', r-1, c));
        }

        if (c > 1) {
            list.addAll(pathRet(p + 'R', r, c-1));
        }

        return list;
    }
}
