package programmers.level2.정렬_그리디;

//  s와 e에서 발사하는 요격 미사일로는 요격할 수 없습니다. 즉 {4,5} 가 있으면 4, 5에서는 안됨

import java.util.Arrays;

public class 요격시스템 {
    public int solution(int[][] targets) {
        int answer = 0;

        // 음수,0 그대로, 양수일때 a 와 b 위치 변경
        Arrays.sort(targets, (a,b) -> {
                    int q = a[0]; int w = b[0];
                    int e = a[1]; int r = b[1];
                    if(q != w){ return q - w;
                    }else { return e-r; }
                });
        int left = 0;
        int right = 0;
        for(int[] t : targets){
            // t[0]은 s, t[1]은 e
            // 1) 아직 쏜 미사일이 없는 첫 선이면
            //    - 미사일을 하나 추가하고, 범위를 이 선으로 정한다
            // 2) 그 외에는 새 선이 현재 범위와 겹치는지 확인한다
            //    - 겹치면: 범위를 좁힌다 (미사일은 추가하지 않는다)
            //    - 안 겹치면: 미사일을 하나 추가하고, 범위를 새 선으로 바꾼다
            int s = t[0];
            int e = t[1];
            if(left == 0 && right == 0){
                answer++;
                left = s;
                right = e;
            } else if (s < right) {
                // 겹침: right를 좁힌다 (위 한 줄)
                left = s;
                right = Math.min(right, e);
            } else {
                // 안 겹침: 미사일 추가, 범위를 새 선으로 바꾼다
                answer++;
                left = s;
                right = e;
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        요격시스템 s = new 요격시스템();
        System.out.println(s.solution(new int[][]{
                {4,5},{4,8},{10,14},{11,13},{5,12},{3,7},{1,4}})); // 3
    }
}