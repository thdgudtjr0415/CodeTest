package programmers.level2.재귀_분할정복;

// 조건 :
// 각 열과 행 마다의 q의 개수는 1개만 존재

//행 번호를 매개변수로 받는 재귀 함수를 만듦
//성공 조건: 행 번호가 끝까지 오면 개수를 1 올림
//각 행에서 열 0 ~ n-1을 하나씩 시도
//안전한지 확인하는 부분: 위쪽 k칸마다 col-k, col, col+k를 확인
//안전하면 퀸을 놓고 다음 행으로 재귀를 호출하고, 돌아오면 퀸을 치움

public class NQueen {
    public int solution(int n) {
        boolean[][] checkArr = new boolean[n][n];
        int answer = placeQueen(checkArr, n, 0);   // 여기서 0은 row(행)
        return answer;
    }

    // placeQueen(row): row행에 퀸을 놓는다
    //   - row == n 이면 count++ 하고 return
    //   - col을 0 ~ n-1 시도
    //   - isSafe(row, col)이면 놓고 → placeQueen(row+1) → 치우기
    //     isSafe(row, col): 위쪽 k칸마다 col-k, col, col+k 확인
    private int placeQueen(boolean[][] checkArr, int n, int row) {
        int count = 0;

        if(row == n) return 1;   // 행을 끝가지 간후에 1 더하기
        for(int i = 0; i < n; i++){     // 여긴 열을 확인
            if(isSafe(checkArr, n, row, i)){  //
                checkArr[row][i] = true;
                count += placeQueen(checkArr, n, row+1);
                checkArr[row][i] = false;
            }
        }
        return count;
    }

//    k를 1부터 위쪽 행이 끝날 때까지 하나씩 올립니다.
//            row - k행에서 col(같은 열)에 퀸이 있으면 부딪힙니다.
//    col - k가 판 안(0 이상)이고 그 칸에 퀸이 있으면 부딪힙니다.
//    col + k가 판 안(n 미만)이고 그 칸에 퀸이 있으면 부딪힙니다.
//    부딪히는 퀸을 하나라도 찾으면 false, 끝까지 없으면 true를 반환합니다.

    private boolean isSafe(boolean[][] checkArr, int n, int row, int col) {
        for(int k = 1; k <= row; k++){
            if(col-k >= 0 && checkArr[row-k][col-k]) return false;
            if(checkArr[row-k][col]) return false;
            if(col+k < n && checkArr[row-k][col+k]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        NQueen s = new NQueen();
        System.out.println(s.solution(4)); // 2
        System.out.println(s.solution(8)); // 92
    }
}