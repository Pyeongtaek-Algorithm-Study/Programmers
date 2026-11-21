import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        String answer = "";
        
        HashMap<String, Integer> map = new HashMap<>();

        // 참여 선수 순회
        for (String part : participant) {
            
            // 참여한 선수 1씩 증가
            map.put(part, map.getOrDefault(part, 0) + 1);
        }

        // 완주 선수 순회
        for (String com : completion) {
            
            // 완주한 선수 1 차감
            map.put(com, map.get(com) - 1);
        }
        
        for (String ans : map.keySet()) {
            
            // 완주 못한 1인 찾기 (0은 완주, 1은 미완주)
            if (map.get(ans) != 0) {
                answer = ans;
                break;
            }
        }
        
        return answer;
    }
}
