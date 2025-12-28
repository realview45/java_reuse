package jongManMe;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class LISExample {
    public static void main(String[] args) throws IOException {
        long startTime = System.currentTimeMillis(); // 코드 시작 시간
        long endTime = System.currentTimeMillis(); // 코드 끝난 시간
        long durationTimeSec = endTime - startTime;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        intA = new int[n];
        cache = new int[n+1];
        var strA = br.readLine().split(" ");
        for(int i=0;i<n;i++){
            intA[i]=Integer.parseInt(strA[i]);
        }
        //System.out.println(lis(intL));
        Arrays.fill(cache,-1);
//        int max =0;
//        for(int i=0;i<n;i++){
//            max = Math.max(max,lis2(i));
//        }
//        System.out.println(max);
        System.out.println(lis3(-1)-1);//가상의 원소를 포함한 길이이므로 -1
        br.close();
    }
    public static int lis(List<Integer> aList){//입력이 리스트라서 메모이제이션 적용이 어렵다.
        if(aList.isEmpty()) return 0;
        int ret =0;
        for(int i=0;i<aList.size();i++){
            List<Integer> bList = new ArrayList<>();
            for(int j=i+1;j<aList.size();j++){
                if(aList.get(i)<aList.get(j)){
                    bList.add(aList.get(j));
                }
            }
            ret = Math.max(ret, 1+lis(bList));
        }
        return ret;
    }
    //1. 원래 주어진 수열 S
    //2. 원래 주어진 수열의 원소 S[i]에 대해, S[i+1 ...]부분 수열에서 S[i]보다 큰 수들만을 포함하는 부분수열
    //(이전에 선택된 수들 포함X)
    static int[] cache;
    static int[] intA;
    static int n;
    public static int lis2(int start){
        if(cache[start]!= -1){
            return cache[start];
        }
        int ret = 1;
        for(int next = start+1; next<n; next++){
            if(intA[start] < intA[next]) ret = Math.max(ret, lis2(next)+1);
        }
        return cache[start] = ret;
    }
    public static int lis3(int start){
        if(cache[start+1]!= -1){
            return cache[start+1];
        }
        int ret = 1;
        for(int next = start+1; next<n; next++){
            if(start==-1|| intA[start] < intA[next]) ret = Math.max(ret, lis3(next)+1);
        }
        return cache[start+1] = ret;
    }
}