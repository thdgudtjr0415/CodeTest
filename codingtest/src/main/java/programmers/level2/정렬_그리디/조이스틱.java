package programmers.level2.정렬_그리디;

public class 조이스틱 {
    public int solution(String name) {
        int answer = 0;
        int move = name.length()-1;
        for(int i = 0; i < name.length(); i++){
            char c = name.charAt(i);
            int up = c - 'A'; // 글자에서 그냥 아스키코드 값으로 빼버림
            int down = 26 - up; // 알파벳 26개니까
            answer += Math.min(up, down);

            int j = i+1;
            while(j < name.length() && name.charAt(j) == 'A'){
                j++;
            }
            int n = name.length();
            int rightFirst = i + i + (n-j); // 오른쪽으로 먼저
            int leftFirst = (n-j) + (n-j) + i; // 왼쪽으로 먼저
            move = Math.min(Math.min(move, rightFirst), leftFirst);

        }
        answer += move;
        return answer;
    }

    public static void main(String[] args) {
        조이스틱 s = new 조이스틱();
        System.out.println(s.solution("JEROEN")); // 56
        System.out.println(s.solution("JAN")); // 23
    }
}
