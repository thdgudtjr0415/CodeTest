package programmers.level2.구현_시뮬레이션;

// 규칙
//혼자서 선공과 후공을 둘 다 맡는다.
//틱택토 게임을 시작한 후 "O"와 "X"를 혼자서 번갈아 가면서 표시를 하면서 진행한다.
// 실수
//"O"를 표시할 차례인데 "X"를 표시하거나 반대로 "X"를 표시할 차례인데 "O"를 표시한다.
//선공이나 후공이 승리해서 게임이 종료되었음에도 그 게임을 진행한다.

//개수 조건: O가 X와 같거나 1개 더 많아야 합니다.
//O가 이기면 O가 X보다 1개 많아야 합니다.
//X가 이기면 O와 X가 같아야 합니다.
//둘 다 이기면 0입니다.

public class 혼자서하는틱택토 {
    public int solution(String[] board) {
        int answer = 1;
        char[][] boardArr = new char[3][3];
        for(int i = 0; i < 3; i++){
            boardArr[i] = board[i].toCharArray();
        }
        int Ocount = 0;
        int Xcount = 0;

        for(int i = 0; i < boardArr.length; i++){
            for(int j = 0; j < boardArr[i].length; j++){
                char c = boardArr[i][j];
                if(c == 'O'){
                    Ocount++;
                }else if(c == 'X'){
                    Xcount++;
                }
            }
        }
        boolean oWin = isWin(boardArr, 'O');
        boolean xWin = isWin(boardArr, 'X');
        // 둘다 이기면 잘못된 판
        if(oWin && xWin){
            return 0;
        }
        // 잘못된 판 X가 더 많은 경우( 선공이 O이기 때문에)
        if(Ocount < Xcount || Ocount - Xcount >= 2){
            return 0;
        }
        // O가 이긴판 && O가 이겼는데 O가 X보다 1개 많지 않다면 잘못된 판
        if(oWin && Ocount - Xcount != 1){
            return 0;
        }
        // X가 이겼는데 O와 X의 개수가 다르면 잘못된 판
        if(xWin && Ocount != Xcount){
            return 0;
        }
        return answer;
    }

    // O 혹은 X가 이겼는지 확인
    //isWin(boardArr, 'O')는 O가 이겼는지 알려줌
    //isWin(boardArr, 'X')는 X가 이겼는지 알려줌
    private boolean isWin(char[][] boardArr, char target){
        for(int i = 0 ; i < 3; i++){
            // 가로 i번째 줄
            if(boardArr[i][0] == target && boardArr[i][1] == target && boardArr[i][2] == target){
                return true;
            }
            // 세로 i번째 줄
            if(boardArr[0][i] == target && boardArr[1][i] == target && boardArr[2][i] == target){
                return true;
            }
        }
        // 대각선 2개
        if(boardArr[0][0] == target && boardArr[1][1] == target && boardArr[2][2] == target){
            return true;
        }
        if(boardArr[0][2] == target && boardArr[1][1] == target && boardArr[2][0] == target){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        혼자서하는틱택토 s = new 혼자서하는틱택토();
        System.out.println(s.solution(new String[]{"O.X", ".O.", "..X"})); // 1
        System.out.println(s.solution(new String[]{"OOO", "...", "XXX"})); // 0
        System.out.println(s.solution(new String[]{"...", ".X.", "..."})); // 0
        System.out.println(s.solution(new String[]{"...", "...", "..."})); // 1
    }
}