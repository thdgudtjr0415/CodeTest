package programmers.level2.그래프_탐색;

// 요청 배열에서
// 1. 문자가 한개면 지게차 사용해서 외부와 맞닿는 것만 뺼수 있음
// 2. 문자가 2개면 그냥 뺄수 있음

// 여기서 주의점은 빼고 나서 배열의 처리와 외부와 맞닿았아 있다라는 즉 범위 밖이나 빠지고 나서의 것이 있어야함

import java.util.ArrayList;
import java.util.List;

public class 지게차와크레인 {
    public int solution(String[] storage, String[] requests) {
        int answer = 0;
        char[][] storageArr = new char[storage.length][];
        for(int i = 0; i < storage.length; i++){
            storageArr[i] = storage[i].toCharArray();
        }

        for(int i = 0; i < requests.length; i++){
            String word = requests[i];
            boolean machine = false; // false 면 지게차(외부에 닿는면만) true 면 크레인(상관없이)
            if(word.length() >= 2){
                machine = true;
                word = word.substring(0,1);
            }

            if(machine){
                crane(storageArr, word);
            }else {
                forklift(storageArr, word);
            }
        }
        for(int i = 0 ; i < storageArr.length; i++){
            for(int j = 0; j < storageArr[i].length; j++){
                char s = storageArr[i][j];
                if(s != '0'){
                    answer++;
                }
            }
        }
        return answer;
    }
    // 모든 칸을 돌면서 word와 같은 지 체크
    // 그 칸이 바깥에서 접근 가능하면 위치를 큐나 list를 모아둠
    // 다 모은 뒤에 한꺼번에 '0'으로 바꿈
    private void forklift(char[][] storageArr, String word) {
        List<int[]> list = new ArrayList<>(); // 위치 모아 놓을 곳
        for(int i = 0; i < storageArr.length; i++){
            for(int j = 0; j < storageArr[i].length; j++){
                char s = storageArr[i][j];
                if(word.equals(String.valueOf(s))){
                    boolean open = isOpen(storageArr, i, j);
                    if(open){
                        list.add(new int[]{i, j});
                    }
                }
            }
        }
        for(int i = 0; i < list.size(); i++){
            int a = list.get(i)[0];
            int b = list.get(i)[1];
            storageArr[a][b] = '0';
        }
    }

    private boolean isOpen(char[][] storageArr, int idxI, int idxJ) {
        int maxRow = storageArr.length;
        int maxCol = storageArr[0].length;
        // 상하좌우
        int[] dr = {-1,1,0,0};
        int[] dc = {0,0,-1,1};

        for(int i = 0; i < 4; i++){
            int row = idxI + dr[i];
            int col = idxJ + dc[i];
            if(row >= maxRow || col >= maxCol || row < 0 || col < 0){
                return true;
            }else if(storageArr[row][col] == '0'){
                boolean[][] checkArr = new boolean[storageArr.length][storageArr[0].length];
                boolean check = reachOutside(storageArr, row, col, checkArr);
                if(check) return true;
            }
        }
        return false;
    }

    private boolean reachOutside(char[][] storageArr, int row, int col, boolean[][] checkArr) {
        int maxRow = storageArr.length;
        int maxCol = storageArr[0].length;

        checkArr[row][col] = true; // 처음에 한번 지나갔던거
        // 상하좌우
        int[] dr = {-1,1,0,0};
        int[] dc = {0,0,-1,1};
        for(int i = 0; i < 4; i++){
            // 범위 밖이면 true
            if(row+dr[i] >= maxRow || col+dc[i] >= maxCol || row+dr[i] < 0 || col+dc[i] < 0){
                return true;
            }else if(storageArr[row+dr[i]][col+dc[i]] != '0' || checkArr[row+dr[i]][col+dc[i]]){
                continue;
            }else {
                if(reachOutside(storageArr, row+dr[i], col+dc[i], checkArr)){
                    return true;
                }
            }
        }

        return false;
    }

    private void crane(char[][] storageArr, String word){
        for(int i = 0 ; i < storageArr.length; i++){
            for(int j = 0; j < storageArr[i].length; j++){
                char s = storageArr[i][j];
                if(word.equals(String.valueOf(s))){
                    storageArr[i][j] = '0';
                }
            }
        }
    }

    public static void main(String[] args) {
        지게차와크레인 s = new 지게차와크레인();
        System.out.println(s.solution(
                new String[]{"AZWQY", "CAABX", "BBDDA", "ACACA"},
                new String[]{"A", "BB", "A"})); // 11
        System.out.println(s.solution(
                new String[]{"HAH", "HBH", "HHH", "HAH", "HBH"},
                new String[]{"C", "B", "B", "B", "B", "H"})); // 4
    }
}
