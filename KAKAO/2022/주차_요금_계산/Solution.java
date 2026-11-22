import java.util.*;

class Solution {

    // 출차 기록이 없는 차는 23:59에 출차한 것으로 처리
    private static final int ENDOUT = 60 * 23 + 59;
    public int[] solution(int[] fees, String[] records) {

        // 아직 출차하지 않은 차
        Map<String, Integer> inTime = new HashMap<>();
        
        // TreeMap으로 차량번호 오름차순 유지
        Map<String, Integer> total = new TreeMap<>();
        
        for (String record : records) {

            String[] parts = record.split(" ");
            int time = toMinutes(parts[0]);
            String car = parts[1];
            if (parts[2].equals("IN")) {

                inTime.put(car, time);
            } else {

                // 출차한 차는 inTime에서 제거해 두어야 미출차 차량만 남음
                total.merge(car, time - inTime.remove(car), Integer::sum);
            }
        }
        
        for (Map.Entry<String, Integer> e : inTime.entrySet()) {

            total.merge(e.getKey(), ENDOUT - e.getValue(), Integer::sum);
        }
        
        int[] answer = new int[total.size()];
        int i = 0;
        
        for (int min : total.values()) {

            answer[i++] = calcFee(fees, min);
        }
        
        return answer;
    }

    // 분 단위 정수로 바꿔야 시각끼리 바로 뺄 수 있음
    private int toMinutes(String hhmm) {

        String[] t = hhmm.split(":");
        return Integer.parseInt(t[0]) * 60 + Integer.parseInt(t[1]);
    }

    private int calcFee(int[] fees, int minutes) {

        int baseTime = fees[0];
        int baseFee = fees[1];
        int unitTime = fees[2];
        int unitFee = fees[3];
        
        if (minutes <= baseTime) {

            return baseFee;
        }
        
        // 초과 시간은 단위 시간으로 올림, (a + b - 1) / b는 정수 올림
        return baseFee + (minutes - baseTime + unitTime - 1) / unitTime * unitFee;
    }
}
