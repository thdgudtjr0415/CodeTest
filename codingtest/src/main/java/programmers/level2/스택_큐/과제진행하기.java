package programmers.level2.스택_큐;

import java.util.*;

public class 과제진행하기 {

    public String[] solution(String[][] plans) {
        Deque<String[]> stack = new ArrayDeque<>();
        List<String> list = new ArrayList<>();
        // 시작 시간을 분으로 바꾸기 위해 매서드 추가
        for(int i = 0; i < plans.length; i++){
            plans[i][1] = toMinutes(plans[i][1]);
        }
        // 덮어쓴 것들을 가지고 정렬(시작 시간 빠른 순으로)
        Arrays.sort(plans, (a,b) -> {
            int x = Integer.parseInt(a[1]);
            int y = Integer.parseInt(b[1]);
            return x-y;
        });
        for(int i = 0; i < plans.length; i++){
            String playName = plans[i][0];
            int start = Integer.parseInt(plans[i][1]);
            int playTime = Integer.parseInt(plans[i][2]);
            // 다음 재생 시작 시간
            int nextStart = 0;
            if(i < plans.length-1){
                nextStart = Integer.parseInt(plans[i+1][1]);
            }
            // 남은 시간 = 걸리는 시간 - (다음 시작 - 지금 시작), 이 값을 plans[i][2]에 덮어씀
            plans[i][2] = String.valueOf(playTime - (nextStart - start));
            if(Integer.parseInt(plans[i][2]) == 0){
                // 다음 과제 시작 시각에 딱 끝남 -> 바로 끝난 목록에 추가
                list.add(playName);
            }else if(Integer.parseInt(plans[i][2]) > 0){
                // 아직 안 끝났는데 다음 과제가 시작 -> 멈춘 과제로 스택에 (마지막 과제도 여기로 들어와 나중에 꺼냄)
                stack.push(plans[i]);
            }else if(Integer.parseInt(plans[i][2]) < 0){
                // 다음 시작 전에 끝남 -> 현재 과제 먼저 끝난 목록에 추가, 남는 시간은 음수 값의 크기
                list.add(playName);
                while(!stack.isEmpty()){
                    String[] remainPlay = stack.pop();
                    remainPlay[2] = String.valueOf(
                            Integer.parseInt(remainPlay[2]) + Integer.parseInt(plans[i][2]));
                    if(Integer.parseInt(remainPlay[2]) > 0){
                        stack.push(remainPlay);
                        break;
                    }else if(Integer.parseInt(remainPlay[2]) == 0) {
                        // 끝난 것 이름 넣기
                        list.add(remainPlay[0]);
                        break;
                    }else {
                        list.add(remainPlay[0]);
                        plans[i][2] = remainPlay[2];
                    }
                }
            }
        }
        while(!stack.isEmpty()){
            String[] s = stack.pop();
            list.add(s[0]);
        }
        return list.stream().toArray(String[] :: new);
    }

    private String toMinutes(String s){
        String[] time = s.split(":");
        return String.valueOf(Integer.parseInt(time[0]) * 60 + Integer.parseInt(time[1]));
    }

    public static void main(String[] args) {
        과제진행하기 s = new 과제진행하기();
        System.out.println(Arrays.toString(s.solution(
                new String[][]{
                        {"korean", "11:40", "30"},
                        {"english", "12:10", "20"},
                        {"math", "12:30", "40"}}))); // ["korean", "english", "math"]
        System.out.println(Arrays.toString(s.solution(
                new String[][]{
                        {"science", "12:40", "50"},
                        {"music", "12:20", "40"},
                        {"history", "14:00", "30"},
                        {"computer", "12:30", "100"}}))); // ["science", "history", "computer", "music"]
        System.out.println(Arrays.toString(s.solution(
                new String[][]{
                        {"aaa", "12:00", "20"},
                        {"bbb", "12:10", "30"},
                        {"ccc", "12:40", "10"}}))); // ["bbb", "ccc", "aaa"]
    }
}