package programmers.level2.탐색;

// 묶음, 1개일때 2개일때... 이라 가정
// 그러면 열의 개수가 n일때 2^n -1 (여기서 1을 빼는 이유는 없는 경우를 뺌)

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class 후보키 {
    public int solution(String[][] relation) {
        List<Integer> keys = new ArrayList<>();
        int answer = 0;
        int n = (int) Math.pow(2, relation[0].length);

        for(int i = 1; i < n; i++){      // 0은 제외 아예 없는 경우부터 하는거라서
            // 튜플의 경우의 수 전부 구하기
            StringBuilder sb = new StringBuilder();
            String binary = Integer.toString(i, 2);
            sb.append(binary).reverse();       // reverse: sb의 k번째 글자가 i의 k번째 자리(k번 열)와 같아지도록 뒤집음
            while(sb.length() < relation[0].length){
                sb.append("0");
            }

            // 경우의 수에 대한 각 튜플들 합쳐서 중복 확인하기
            HashSet<String> set = new HashSet<>();
            for(int j = 0; j < relation.length; j++){
                String word = "";
                for(int k = 0; k < sb.length(); k++){
                    if(sb.charAt(k) == '1'){
                        word += relation[j][k];
                    }
                }
                set.add(word);
            }
            // relation의 행의 갯수와 set의 size가 같다면 그건 유일성이 보장된 것들
            if(set.size() == relation.length){
                boolean contains = false;
                for(int key : keys){
                    if((i & key) == key){      // 여기서 비트 연산자 &를 써서 한번 사용
                        contains = true;
                    }
                }
                if(!contains){
                    answer++;
                    keys.add(i);
                }
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        후보키 s = new 후보키();
        System.out.println(s.solution(new String[][]{
                {"100","ryan","music","2"},
                {"200","apeach","math","2"},
                {"300","tube","computer","3"},
                {"400","con","computer","4"},
                {"500","muzi","music","3"},
                {"600","apeach","music","2"}})); // 2
    }
}