package programmers.level2.재귀_분할정복;

import java.util.*;

//n명의 카카오톡 사용자들에게 이모티콘 m개를 할인하여 판매합니다.
//이모티콘마다 할인율은 다를 수 있으며, 할인율은 10%, 20%, 30%, 40% 중 하나로 설정됩니다.
//카카오톡 사용자들은 다음과 같은 기준을 따라 이모티콘을 사거나, 이모티콘 플러스 서비스에 가입합니다.
//
//각 사용자들은 자신의 기준에 따라 일정 비율 이상 할인하는 이모티콘을 모두 구매합니다.
//각 사용자들은 자신의 기준에 따라 이모티콘 구매 비용의 합이 일정 가격 이상이 된다면,
// 이모티콘 구매를 모두 취소하고 이모티콘 플러스 서비스에 가입합니다.

public class 이모티콘할인행사 {

    public int[] solution(int[][] users, int[] emoticons) {
        // 먼저 지정 할인율
        int[] discountRate = {10,20,30,40};
        int[] discount = new int[emoticons.length];
        // 가입자수, 매출(여기서 이모티콘 플러스에 가집하면 매출에 더하는거 아님)
        // 처음엔 가입자, 매출 없으니까 0, 0 으로 시작
        int[] answer = {0, 0};

        dfs(0, discount, discountRate, users, emoticons, answer);

        return answer;
    }

    private void dfs(int i, int[] discount, int[] discountRate, int[][] users, int[] emoticons, int[] answer) {
        // 이모티콘 개수
        int m = emoticons.length;
        // 처음에 지정한 i와 이모티콘 개수가 같아지면 이제 계산 calc으로 넘어가기
        // 이유는 이제 각각의 discount를 다 채웠으니 그걸로 계산해서 이모티콘 플러스 가입자랑 매출 판별
        if(i == m){
            calc(discount, users, emoticons, answer);
            return;
        }
        // 여기서 경우의 수 전부 판별해야함, 각각의 이모티콘마다 할인율이 중복도 봐야함
        for(int k = 0; k < 4; k++){
            discount[i] = discountRate[k];
            dfs(i+1, discount, discountRate, users, emoticons, answer);
        }
    }

    private void calc(int[] discount, int[][] users, int[] emoticons, int[] answer) {
        int plusCount = 0; // 이모티콘 플러스 가입자
        int totalSales = 0; // 이모티콘 플러스 가입자 이외의 매출들 합

        for(int u = 0; u < users.length; u++){
            int userRate = users[u][0];
            int userPrice = users[u][1];
            // 각 사용자가 구매한 가격 합
            int sum = 0;

            for(int d = 0; d < discount.length; d++){
                int disRate = discount[d];
                if(disRate >= userRate){
                    sum += emoticons[d] - (emoticons[d]*disRate/100);
                }
            }
            if(sum >= userPrice){
                plusCount++;
            }else {
                totalSales += sum;
            }
        }
        if(plusCount > answer[0]){
            answer[0] = plusCount;
            answer[1] = totalSales;
        }else if(plusCount == answer[0]){
            answer[1] = Math.max(answer[1], totalSales);
        }
    }

    public static void main(String[] args) {
        이모티콘할인행사 s = new 이모티콘할인행사();
        System.out.println(Arrays.toString(s.solution(
                new int[][]{{40, 10000}, {25, 10000}},
                new int[]{7000, 9000}))); // [1, 5400]
        System.out.println(Arrays.toString(s.solution(
                new int[][]{{40, 2900}, {23, 10000}, {11, 5200}, {5, 5900}, {40, 3100}, {27, 9200}, {32, 6900}},
                new int[]{1300, 1500, 1600, 4900}))); // [4, 13860]
    }
}

