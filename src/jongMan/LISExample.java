package jongMan;


import java.util.Arrays;

public class LISExample {
    static int n;
    static int[] S = new int[100];
    static int[] cache = new int[100];

    /**
     * S[start]에서 시작하는 증가 부분 수열 중 최대 길이를 반환한다.
     */
    public static int lis2(int start) {
        // 1. 메모이제이션 확인
        if (cache[start] != -1) {
            return cache[start];
        }

        // 2. 항상 S[start]는 포함되므로 길이는 최소 1
        int ret = 1;

        // 3. 현재 위치(start) 이후의 원소들을 순회
        for (int next = start + 1; next < n; ++next) {
            // 현재 값보다 큰 값이 나오면 그 값을 시작으로 하는 LIS를 재귀 호출
            if (S[start] < S[next]) {
                ret = Math.max(ret, lis2(next) + 1);
            }
        }

        // 4. 결과 저장 및 반환
        return cache[start] = ret;
    }

    public static void main(String[] args) {
        // 예시 데이터 설정
        int[] input = {1, 3, 2, 5, 4};
        n = input.length;
        for (int i = 0; i < n; i++) S[i] = input[i];

        // 캐시를 -1로 초기화 (아직 계산되지 않았음을 의미)
        Arrays.fill(cache, -1);

        // 전체 배열에서 각 위치를 시작점으로 했을 때의 최대 길이를 구함
        int maxLen = 0;
        for (int i = 0; i < n; i++) {
            maxLen = Math.max(maxLen, lis2(i));
        }

        System.out.println("최장 증가 부분 수열의 길이: " + maxLen);
    }
}

