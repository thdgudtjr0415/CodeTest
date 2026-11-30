package programmers.level2.정렬_그리디;

//사용할 수 있는 곡괭이중 아무거나 하나를 선택해
//한 번 사용하기 시작한 곡괭이는 사용할 수 없을 때까지 사용, 즉 5개씩
//광물은 주어진 순서대로만 캘 수 있습니다.
//광산에 있는 모든 광물을 캐거나, 더 사용할 곡괭이가 없을 때까지 광물을 캡니다.
// picks는 [dia, iron, stone] 순서로 되어있음

import java.util.Arrays;

public class 광물캐기 {
    public int solution(int[] picks, String[] minerals) {
        int answer = 0;

        // 광물을 5개씩 묶기
        int count = (minerals.length + 4)/5;
        String[][] groups  = new String[count][];

        int index = 0;
        for(int i = 0; i < count; i++){
            groups[i] = new String[Math.min(5, (minerals.length - (i*5)))];
            for(int j = 0; j < groups[i].length; j++){
                groups[i][j] = minerals[index++];
            }
        }
        // 사용 가능한 곡괭이 수
        int pickCount = Arrays.stream(picks).sum();
        // count 는 묶음의 갯수, 곡괭이보다 묶음이 많으면 앞의 묶음만 캔다
        int target = Math.min(count, pickCount);

        // 묶음별 {묶음 번호, 돌 곡괭이 기준 피로도}
        int[][] mineralsSum = new int[target][2];
        for(int i = 0; i < mineralsSum.length; i++){
            int sum = 0;
            for(int j = 0; j < groups[i].length; j++){
                if(groups[i][j].equals("diamond")){
                    sum += 25;
                }else if(groups[i][j].equals("iron")){
                    sum += 5;
                }else {
                    sum += 1;
                }
            }
            mineralsSum[i] = new int[]{i, sum};
        }
        // 피로도 큰 것부터 정렬(몇 번째 묶음인지도 포함)
        Arrays.sort(mineralsSum, (a,b) ->{ int x = a[1]; int y = b[1]; return y-x;});
        // table[곡괭이][광물] = 피로도
        int[][] table = {{1,1,1},{5,1,1},{25,5,1}};

        for(int i = 0; i < mineralsSum.length; i++){
            String[] group = groups[mineralsSum[i][0]];
            // 남은 곡괭이 중 가장 좋은 것 정하기
            int pick = 0;
            while(picks[pick] == 0) pick++;
            // 정했으면 하나 사용하기
            picks[pick]--;

            for(int j = 0; j < group.length; j++){
                String ore = group[j];
                if(ore.equals("diamond")){
                    answer += table[pick][0];
                }else if(ore.equals("iron")){
                    answer += table[pick][1];
                }else {
                    answer += table[pick][2];
                }
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        광물캐기 s = new 광물캐기();
        System.out.println(s.solution(new int[]{1, 3, 2},
                new String[]{"diamond", "diamond", "diamond", "iron", "iron", "diamond", "iron", "stone"})); // 12
        System.out.println(s.solution(new int[]{0, 1, 1},
                new String[]{"diamond", "diamond", "diamond", "diamond", "diamond", "iron", "iron", "iron", "iron", "iron", "diamond"})); // 50
    }
}
