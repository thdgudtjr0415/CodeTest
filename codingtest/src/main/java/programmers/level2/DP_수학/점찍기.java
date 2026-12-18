package programmers.level2.DP_수학;

//x를 0, 2, 4, ...처럼 k씩 늘립니다. (x가 d를 넘으면 멈춥니다.)
//x마다 y의 한계 √(d² - x²)를 구합니다.
//y의 개수는 (한계 / k)를 내림한 값 + 1입니다.
//이 개수를 전부 더합니다.

public class 점찍기 {
    public long solution(int k, int d) {
        long answer = 0;

        for(long x = 0; x <= d; x+=k){
            long xLimit = (long) Math.sqrt(((long) d * d) - (x * x));
            long yCount = (long) (Math.ceil((xLimit/(long)k)))+1;
            answer += yCount;
        }
        return answer;
    }

    public static void main(String[] args) {
        점찍기 s = new 점찍기();
        System.out.println(s.solution(2, 4)); // 6
        System.out.println(s.solution(1, 5)); // 26
    }
}