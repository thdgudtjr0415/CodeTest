package programmers.level2.DP_수학;

//지나간 칸 = 시작 칸 1개 + 선을 넘는 곳의 수
//선을 넘는 곳 = 안쪽 선의 수 - 꼭짓점에서 겹친 수
//꼭짓점에서 겹친 수 = 최대공약수 - 1
// 즉 지나가는 칸 = 시작 칸1개 + (안쪽 선의 수 - (최대공약수 -1))
// 지나간 칸 = 1 + (W-1) + (H-1) - (g-1)

public class 멀쩡한사각형 {
    public long solution(int w, int h) {
        long answer = 1;

        long crossCount = w-1 + h-1 - (long)(gcd(w, h) - 1);
        long passed = 1 + crossCount;
        answer = (long)w*h - passed;
        return answer;
    }

    private int gcd(int w, int h) {
        if(h == 0) return w;
        return gcd(h, w%h);
    }

    public static void main(String[] args) {
        멀쩡한사각형 s = new 멀쩡한사각형();
        System.out.println(s.solution(8, 12)); // 80
    }
}