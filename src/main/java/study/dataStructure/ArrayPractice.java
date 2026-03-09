package study.dataStructure;

public class ArrayPractice {
    /**
     *  배열(Array)
     *  특징 :
     *   - 고정된 크기를 가지는 자료구조
     *   - 인덱스를 통해 요소에 접근 가능
     *   - 연속된 메모리 공간에 저장
     * <p>
     *   시간 복잡도 :
     *   - 접근 : O(1)
     *   - 검색 : O(n)
     *   - 삽입 : O(n)
     *   - 삭제 : O(n)
     * <p>
     *   언제 사용?
     *   - 빠른 인덱스 접근이 필요한 경우
     *   - DP 테이블
     *   - 방문 체크 배열
     *   - 누적합
     * <p>
     *   * DP 테이블 :
     *   - DP (Dynamic Programming) 은 문제를 작은 문제로 나누고, 그 결과를 저장해서 재사용하는 알고리즘 기법.
     *   - 이때 저장하는 공간(배열 또는 리스트) 를 DP 테이블
     * <p>
     * 즉, DP 테이블 = 이미 계산한 결과를 저장하는 배열
     *
     *
     *
     */

    public static void main(String[] args) {
        ArrayPractice.arrayPractice();
        ArrayPractice.fibonacci();
    }

    // 누적합
    public static void arrayPractice() {
        int[] arr = {1,2,3,4,5};

        int[] prefix = new int[arr.length + 1];

        for(int i=1;i<=arr.length;i++){
            prefix[i] = prefix[i-1] + arr[i-1];
            System.out.println(prefix[i]);
        }

        int l = 2, r = 4;
        System.out.println(prefix[r] - prefix[l-1]);
    }

    // 피보나치 수열
    public static void fibonacci() {
        int n = 10;
        int[] fib = new int[n + 1]; // DP 테이블

        fib[1] = 1;
        fib[2] = 1;
        for (int i = 3; i <= n; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }

        for (int i = 1; i <= n; i++) {
            System.out.println("Fibonacci(" + i + ") = " + fib[i]);
        }
    }


}
