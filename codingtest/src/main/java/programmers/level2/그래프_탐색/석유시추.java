package programmers.level2.그래프_탐색;

//각 석유 덩어리 마다 1을 발견하면 퍼지면서 그 부분에 순서대로 1, 2, 3 이런식으로 순서를 매길것
//그리고 그것들을 해시맵에 넣어서 1,8 / 2,7 / 3,1 이런식으로 전부 저장을 해놓고
//각 열을 돌면서 번호들을 관통할테니 그것들을 겹치지 않게 list로 모아 놓고
//겹치지 않은 각 번호들을 가지고 value들을 뽑아서 더하면 각 열에 대한 총석유량이 나올테니
//그걸로 판단

import java.util.*;

public class 석유시추 {
    public int solution(int[][] land) {
        List<Integer> list = new ArrayList<>();
        int answer = 0;
        // 배열 새로 만들어서 번호 매기기
        int[][] arr = new int[land.length][land[0].length];
        // 각 석유 덩어리 체크하기
        int num = 0;
        for(int i = 0; i < land.length; i++){
            for(int j = 0; j < land[i].length; j++){
                int n = land[i][j];
                if(n == 1 && arr[i][j] == 0){
                    num++;
                    int count = checkArr(land, arr, i, j, num);
                    list.add(count); // 각 번호에 대해서 몇개씩 나오는지
                }
            }
        }

        // 이제 열로 돌면서 번호가 뭐뭐 뽑히는지 보기
        for(int i = 0; i < arr[0].length; i++){
            Set<Integer> oil = new HashSet<>();
            int sum = 0;
            for(int j = 0; j < arr.length; j++){
                if(arr[j][i] != 0){
                    oil.add(arr[j][i]);
                }
            }
            for(int n : oil){
                sum += list.get(n-1);
            }
            answer = Math.max(answer, sum);
        }
        return answer;
    }

    //① 시작 칸에 번호를 찍고 큐에 넣어.
    //② 큐에서 한 칸을 꺼내.
    //③ 그 칸의 이웃 중 "땅이 1이고 번호가 없는 칸"을 큐에 넣어.
    //④ 큐가 빌 때까지 ②~③을 반복해.

    private int checkArr(int[][] land, int[][] arr, int i, int j, int num) {
        Queue<int[]> queue = new ArrayDeque<>();
        int maxRow = arr.length;
        int maxCol = arr[0].length;
        // 상하좌우
        int[] dr = {-1,1,0,0};
        int[] dc = {0,0,-1,1};

        // 시작칸
        arr[i][j] = num;
        queue.offer(new int[]{i, j});

        // 그 번호에 대한 칸 수 세기
        int count = 0;

        while(!queue.isEmpty()){
            int[] queueArr = queue.poll();
            count++;
            for(int a = 0; a < 4; a++){
                int nextRow = queueArr[0] + dr[a];
                int nextCol = queueArr[1] + dc[a];

                if(nextRow >= 0 && nextCol >= 0 && nextRow < maxRow && nextCol < maxCol){
                    if(land[nextRow][nextCol] == 1 && arr[nextRow][nextCol] == 0){
                        arr[nextRow][nextCol] = num;
                        queue.offer(new int[]{nextRow, nextCol});
                    }
                }
            }
        }
        return count;
    }


    public static void main(String[] args) {
        석유시추 s = new 석유시추();
        System.out.println(s.solution(
                new int[][]{
                        {0, 0, 0, 1, 1, 1, 0, 0},
                        {0, 0, 0, 0, 1, 1, 0, 0},
                        {1, 1, 0, 0, 0, 1, 1, 0},
                        {1, 1, 1, 0, 0, 0, 0, 0},
                        {1, 1, 1, 0, 0, 0, 1, 1}})); // 9
        System.out.println(s.solution(
                new int[][]{
                        {1, 0, 1, 0, 1, 1},
                        {1, 0, 1, 0, 0, 0},
                        {1, 0, 1, 0, 0, 1},
                        {1, 0, 0, 1, 0, 0},
                        {1, 0, 0, 1, 0, 1},
                        {1, 0, 0, 0, 0, 0},
                        {1, 1, 1, 1, 1, 1}})); // 16
    }
}
