package jongMan;

import java.util.Arrays;

public class LISOptimized {
    static int n;
    static int[] S = new int[100];
    // start가 -1부터 시작하므로 인덱스 보정을 위해 크기를 101로 설정
    static int[] cache = new int[101];

    /**
     * S[start]에서 시작하는 증가 부분 수열 중 최대 길이를 반환한다.
     * start는 -1(가상의 시작점)부터 시작할 수 있다.
     */
    public static int lis3(int start) {
        // 1. 메모이제이션: start가 -1일 수 있으므로 cache[start + 1]을 사용
        if (cache[start + 1] != -1) {
            return cache[start + 1];
        }

        // 2. S[start]는 항상 존재한다고 가정하므로 길이는 최하 1
        int ret = 1;

        // 3. 다음 숫자를 찾는 과정
        for (int next = start + 1; next < n; ++next) {
            // 가상의 시작점(-1)이거나, 현재 값보다 큰 값이면 재귀 호출
            if (start == -1 || S[start] < S[next]) {
                ret = Math.max(ret, lis3(next) + 1);
            }
        }

        // 4. 결과 저장 (인덱스 보정 주의)
        return cache[start + 1] = ret;
    }

    public static void main(String[] args) {
        // 예시 데이터
        int[] input = {1, 3, 2, 5, 4};
        n = input.length;
        for (int i = 0; i < n; i++) S[i] = input[i];

        // 캐시 초기화
        Arrays.fill(cache, -1);

        // lis3(-1)은 가상의 원소 S[-1]을 포함한 길이이므로, 결과에서 1을 뺌
        int result = lis3(-1) - 1;
        System.out.println("최장 증가 부분 수열의 길이: " + result);
    }
}