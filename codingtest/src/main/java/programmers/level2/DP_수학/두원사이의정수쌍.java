package programmers.level2.DP_수학;

public class 두원사이의정수쌍 {
    public long solution(int r1, int r2) {
        // 큰원
        long bigCircleCount = 0;
        for(long x = 0; x <= r2; x++){
            long count = 0;
            // 수식은 피타고라스 정리 사용해서 x^2 + y^2 = r2^2를 봐야함
            // 그럼 이걸 정리하면 x는 반복문에서 주고 r2도 파라미터로 주니까
            // y = (long)Math.sqrt(r2^2 - x^2)
            long y = (long) Math.sqrt((long)r2*r2 - x*x);
            count += 2*y + 1;

            if(x == 0){
                bigCircleCount += count;
            }else {
                bigCircleCount += count*2;
            }
        }
        // 작은원
        long smallCircleCount = 0;
        for(long x = 0; x < r1; x++){
            long count = 0;
            long y = (long) Math.ceil(Math.sqrt((long)r1*r1 - x*x)) - 1;
            count += 2*y + 1;
            if(x == 0){
                smallCircleCount += count;
            }else {
                smallCircleCount += count*2;
            }
        }

        return bigCircleCount - smallCircleCount;
    }

    public static void main(String[] args) {
        두원사이의정수쌍 s = new 두원사이의정수쌍();
        System.out.println(s.solution(2, 3)); // 20
    }
}