import java.util.*;

class Solution {
    public int solution(int[][] data, int col, int row_begin, int row_end) {
        int answer = 0;

        // col 번째 컬럼값을 기준으로 오름차순 정렬, 만약 그 값이 동일하면 기본키인 첫번째 컬럼으로 값을 기준으로 내림차순
        Comparator<int[]> sortRule = new Comparator<int[]>() {

            @Override
            public int compare(int[] row1, int[] row2) {

                int colIdx = col - 1;

                // col번째 컬럼 값이 같을 경우, 첫 번째 컬럼 기준으로 내림차순
                if (row1[colIdx] == row2[colIdx]) {

                    return Integer.compare(row2[0], row1[0]);
                }

                // col번째 오름차순 정렬
                return Integer.compare(row1[colIdx], row2[colIdx]);
            }
        };

        // data 배열을 sortRule 방식으로 정렬
        Arrays.sort(data, sortRule);

        // System.out.println(
        //         Arrays.deepToString(data)
        // );

        for (int i = row_begin; i <= row_end; i++) {

            int sum = 0;

            for (int val : data[i - 1]) {

                sum += val % i;
            }

            // XOR 연산
            answer ^= sum;
        }

        return answer;
    }
}