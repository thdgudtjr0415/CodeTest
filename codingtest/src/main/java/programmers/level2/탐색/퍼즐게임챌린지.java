package programmers.level2.탐색;

// 현재 퍼즐의 난이도를 diff
// 현재 퍼즐의 소요 시간을 time_cur, 이전 퍼즐의 소요 시간을 time_prev
// 당신의 숙련도를 level
// 전체 제한 시간 limit
// 제한 시간 내에 퍼즐을 모두 해결하기 위한 숙련도의 최솟값

// 1. diff <= level, 퍼즐 안틀림, time_cur 만큼 시간 사용 해결
// 2. diff > level, diff-level 번 틀림, 퍼즐 틀릴때 마다 time_cur 만큼 시간 소비
//    추가로 time_prev 만큼의 시간을 사용해 이전 퍼즐 다시 풀고와야함, 이때 이전 퍼즐은 난이도 상관 없이 안 틀림
//    diff - level번 틀린 이후에 다시 퍼즐을 풀면 time_cur만큼의 시간을 사용하여 퍼즐을 해결

// n 은 diff - level
// (time_cur + time_prev) * n + time_cur 이게 푸는 방식인듯
// 그리고 이전 문제가 없는경우 time_prev = 0
// 직접 계산을 해보니 level이 높을수록 시간이 적게 걸림 높은 level중에서 가장 작은 level을 고르는 문제

import java.util.Arrays;

public class 퍼즐게임챌린지 {
    public int solution(int[] diffs, int[] times, long limit) {
        int answer = 0;
        // 중앙값
        int start = 1; // 문제에 항상 1부터 시작인거 나와있음
        int end = Arrays.stream(diffs).max().getAsInt();   // 이거 stream 형식 잘 보기 많이 씀

        while(start != end){
            // 중앙값 level
            int mid = (start+end)/2;
            long timeSum = 0;
            // 각 퍼즐 마다 timeSum에 더하기
            for(int i = 0; i < diffs.length; i++){
                int diff = diffs[i];
                int time_cur = times[i];
                int time_prev = 0;
                if(i > 0){
                    time_prev = times[i-1];
                }
                if(diff <= mid){
                    timeSum += time_cur;
                }else {
                    timeSum += (long)(time_cur + time_prev) * (diff - mid) + time_cur;
                }
            }
            if(timeSum <= limit){
                end = mid;
            }else {
                start = mid + 1; // else 지금 mid의 총시간이 limet 보다 넘는 거니까 mid를 빼고 계산
            }
        }
        answer = start;
        return answer;
    }

    public static void main(String[] args) {
        퍼즐게임챌린지 s = new 퍼즐게임챌린지();
        System.out.println(s.solution(new int[]{1, 5, 3}, new int[]{2, 4, 7}, 30)); // 3
        System.out.println(s.solution(new int[]{1, 4, 4, 2}, new int[]{6, 3, 8, 2}, 59)); // 2
        System.out.println(s.solution(new int[]{1, 328, 467, 209, 54}, new int[]{2, 7, 1, 4, 3}, 1723)); // 294
        System.out.println(s.solution(new int[]{1, 99999, 100000, 99995}, new int[]{9999, 9001, 9999, 9001}, 3456789012L)); // 39354
    }
}
