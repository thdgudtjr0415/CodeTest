package programmers.level2.DP_수학;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// 1. answer의 길이는 end - begin +1
// 2. for문을 0 ~ answer.length만큰 돌리면서 규칙을 수행
// 3. n 일 때, 가장 첫 블록은 n * 2번째 위치에 설치, 그 다음은 n * 3, 그 다음은 n * 4...
// 위치의 약수 중 자기 자신을 제외하고 천만 이하인 가장 큰 값이 답
// 약수가 없으면(소수) 답은 1입니다.
//이때 x/d가 천만 이하이면 그 값이 후보입니다. 그렇지 않으면 d가 후보입니다.

public class 숫자블록 {
    public int[] solution(long begin, long end) {
        List<Long> list = new ArrayList<>();

        for(long i = begin; i <= end; i++){
            list.add(getBlockNumber(i));
        }
        return list.stream().mapToInt(Long::intValue).toArray();
    }
//pos가 1이면 0을 return 합니다. (블록이 안 놓입니다.)
//그 외에는 pos의 약수 중 자기 자신을 뺀 가장 큰 값이 답입니다. 단, 천만 이하여야 합니다.
//약수가 하나도 없으면(소수) 1을 return 합니다.

//약수를 찾는 방법
//2부터 √pos까지 d를 확인합니다.
//pos % d == 0이면 약수 짝은 d와 pos/d입니다.
//그중 천만 이하인 값이 후보이고, 가장 큰 후보가 답입니다.
    private long getBlockNumber(long n){
        if(n == 1) return 0;

        long best = 1;
        for(long i = 2; i*i <= n; i++){
            if(n%i == 0){
                if(n/i<= 10000000){
                    return n/i;
                }
                best = i;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        숫자블록 s = new 숫자블록();
        System.out.println(Arrays.toString(s.solution(1, 10))); // [0, 1, 1, 2, 1, 3, 1, 4, 3, 5]
    }
}