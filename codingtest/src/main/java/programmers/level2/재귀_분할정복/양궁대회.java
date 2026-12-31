package programmers.level2.재귀_분할정복;

import java.util.Arrays;

// 배열은 10 점 수터 9,8,7...
//어피치가 먼저 n발을 쐈고, 그 결과가 info입니다. (0번 칸이 10점, 10번 칸이 0점)
//라이언이 n발을 쏩니다.
//어떤 점수에 라이언이 더 많이 맞히면 라이언이 그 점수를 가져갑니다.
//같거나 적으면 어피치가 가져갑니다. (둘 다 0발이면 아무도 안 가져갑니다.)
//점수 차가 가장 크게 이기는 화살 배치를 return 합니다.
//이길 수 없으면 [-1]입니다.

public class 양궁대회 {
    public int[] solution(int n, int[] info) {
        int[] answer = new int[info.length];
        int[] bestDiff = new int[1];
        int[] ryan = new int[info.length];
        dfs(info, 0, n, ryan, answer, bestDiff);
        if(bestDiff[0] == 0){
            answer = new int[]{-1};
        }
        return answer;
    }

    void dfs(int[] info, int idx, int remain, int[] ryan, int[] answer, int[] bestDiff) {
        // 1. idx가 10이면  남은 화살을 10번 칸에 넣고 리턴
        // idx == 10에서 점수 차를 계산해 가장 좋은 배치 저장하기
        if(idx == 10){
            ryan[idx] = remain;
            int apeachScore = 0;
            int ryanScore = 0;
            for(int i = 0; i < 10; i++){
                if(info[i] == 0 && info[i] == ryan[i]){
                    continue;
                }else if(info[i] >= ryan[i]){
                    apeachScore += 10 - i;
                }else {
                    ryanScore += 10 - i;
                }
            }
            if(bestDiff[0] < ryanScore - apeachScore){
                bestDiff[0] = ryanScore - apeachScore;
                for(int j = 0; j < ryan.length; j++){
                    answer[j] = ryan[j];
                }
            }else if(bestDiff[0] == ryanScore - apeachScore){
                for(int j = ryan.length - 1; j >= 0; j--){
                    if(answer[j] < ryan[j]){
                        for(int k = 0; k < ryan.length; k++){
                            answer[k] = ryan[k];
                        }
                        break;
                    }else if(answer[j] > ryan[j]){
                        break;
                    }else {
                        continue;
                    }
                }
            }

            return;
        }
        // 2. O: 화살이 충분하면, idx번 칸에 쏘고 다음 칸으로
        if (info[idx] < remain) {  // 화살이 충분하면
            // ryan[idx]에 쏜 수 넣기
            ryan[idx] = info[idx] + 1;
            // dfs 부르기 (remain에서 쏜 수를 빼기)
            dfs(info, idx+1, remain - ryan[idx], ryan, answer, bestDiff);
        }

        // 3. X: 쏘지 않고 다음 칸으로(화살 안쓰니까 remain그대로)
        ryan[idx] = 0;
        dfs(info, idx+1, remain, ryan, answer, bestDiff);
    }

    public static void main(String[] args) {
        양궁대회 s = new 양궁대회();
        System.out.println(Arrays.toString(s.solution(
                5, new int[]{2,1,1,1,0,0,0,0,0,0,0}))); // [0, 2, 2, 0, 1, 0, 0, 0, 0, 0, 0]
        System.out.println(Arrays.toString(s.solution(
                1, new int[]{1,0,0,0,0,0,0,0,0,0,0}))); // [-1]
        System.out.println(Arrays.toString(s.solution(
                9, new int[]{0,0,1,2,0,1,1,1,1,1,1}))); // [1, 1, 2, 0, 1, 2, 2, 0, 0, 0, 0]
        System.out.println(Arrays.toString(s.solution(
                10, new int[]{0,0,0,0,0,0,0,0,3,4,3}))); // [1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 2]
    }
}
