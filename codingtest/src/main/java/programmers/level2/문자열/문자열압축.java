package programmers.level2.문자열;

// "aabbaccc"의 경우 "2a2ba3c"(문자가 반복되지 않아 한번만 나타난 경우 1은 생략함) 단어들도 가능
// "ababcdcdababcdcd"의 경우 문자를 1개 단위로 자르면 전혀 압축되지 않지만,
// 2개 단위로 잘라서 압축한다면 "2ab2cd2ab2cd"로 표현
// 8개 단위로 잘라서 압축한다면 "2ababcdcd"로 표현
// 줄일수 잇는건 s의 길이의 반까지만 s.length/2

public class 문자열압축 {
    public int solution(String s) {
        int answer = s.length();

        for(int len = 1; len <= s.length()/2; len++){ // 끊어 읽을 길이
            StringBuilder sb = new StringBuilder();
            String prev = ""; // 전단어 봐서 같으면 올려야함
            int count = 1; // 처음 연속되는건 자기자신 포함 무조건 1부터 시작이니까
            for(int j = 0; j < s.length(); j+=len){
                String word = s.substring(j, Math.min(j+len, s.length()));
                if(word.equals(prev)){
                    count++;
                }else {
                    if(count == 1){
                        sb.append(prev);
                    }else {
                        sb.append(count+prev);
                    }
                    prev = word;
                    count = 1;  // 카운트 1로 초기화
                }
            }
            // 마지막 단어들 붙이기
            if(count == 1){
                sb.append(prev);
            }else {
                sb.append(count+prev);
            }
            answer = Math.min(answer, sb.length());
        }

        return answer;
    }

    public static void main(String[] args) {
        문자열압축 s = new 문자열압축();
        System.out.println(s.solution("aabbaccc")); // 7
        System.out.println(s.solution("ababcdcdababcdcd")); // 9
        System.out.println(s.solution("abcabcdede")); // 8
        System.out.println(s.solution("abcabcabcabcdededededede")); // 14
        System.out.println(s.solution("xababcdcdababcdcd")); // 17
    }
}
