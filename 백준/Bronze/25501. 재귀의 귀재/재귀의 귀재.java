import java.io.*;
import java.util.*;

public class Main {
    static int cnt = 0;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tc = Integer.parseInt(br.readLine());
        for(int i=1; i<=tc; i++){
            String s = br.readLine();
            String[] sArr = s.split("");
            cnt = 0;
            System.out.println(isPalindrome(sArr) + " " + cnt);
        }
    }
    static int isPalindrome(String[] sArr){
        return recursion(sArr, 0, sArr.length - 1);
    }
    static int recursion(String[] sArr, int l, int r){
        cnt++;
        if(l >= r) return 1;
        else if(!sArr[l].equals(sArr[r])) return 0;
        else return recursion(sArr, l+1, r-1);
    }
}
