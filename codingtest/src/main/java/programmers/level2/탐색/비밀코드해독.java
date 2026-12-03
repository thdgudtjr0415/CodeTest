package programmers.level2.탐색;


public class 비밀코드해독 {

    public int solution(int n, int[][] q, int[] ans) {
        int answer = 0;
        for(int a = 1; a <= n; a++){
            for(int b = a+1; b <= n; b++){
                for(int c = b+1; c <= n; c++){
                    for(int d = c+1; d <= n; d++){
                        for(int e = d+1; e <= n; e++){
                            // 후보 비밀코드
                            int[] code = {a,b,c,d,e};
                            boolean possible = true;

                            for(int i = 0; i < q.length; i++){
                                int count = 0;
                                for(int j = 0; j < q[i].length; j++){
                                    int num = q[i][j];
                                    for(int k = 0; k < code.length; k++){
                                        if(num == code[k]){
                                            count++;
                                        }
                                    }
                                }
                                if(ans[i] != count){
                                    possible = false;
                                    break;
                                }
                            }
                            if(possible){
                                answer++;
                            }
                        }
                    }
                }
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        비밀코드해독 s = new 비밀코드해독();
        System.out.println(s.solution(
                10,
                new int[][]{
                        {1, 2, 3, 4, 5},
                        {6, 7, 8, 9, 10},
                        {3, 7, 8, 9, 10},
                        {2, 5, 7, 9, 10},
                        {3, 4, 5, 6, 7}},
                new int[]{2, 3, 4, 3, 3})); // 3
        System.out.println(s.solution(
                15,
                new int[][]{
                        {2, 3, 9, 12, 13},
                        {1, 4, 6, 7, 9},
                        {1, 2, 8, 10, 12},
                        {6, 7, 11, 13, 15},
                        {1, 4, 10, 11, 14}},
                new int[]{2, 1, 3, 0, 1})); // 5
    }
}
