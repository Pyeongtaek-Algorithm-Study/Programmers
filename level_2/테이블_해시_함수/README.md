### 문제 이름 : 테이블 해시 함수

- **문제 사이트** : https://school.programmers.co.kr/learn/courses/30/lessons/147354
- **Level** : 2
- **알고리즘 유형** : 정렬, 구현, 비트 연산(XOR)
- **시간복잡도** : O(N log N)

---

### 풀이

1. `Comparator`를 정의하여 `col`번째 컬럼(`col - 1`) 기준으로 오름차순 정렬.
2. `col`번째 컬럼 값이 같다면 첫 번째 컬럼(`0`번 인덱스) 기준으로 내림차순 정렬.
3. `row_begin`부터 `row_end`까지 행(`data[i - 1]`)을 순회.
4. 각 행의 원소들을 행 번호 `i`로 나눈 나머지의 합(`sum`)을 계산.
5. 구한 `sum` 값을 별도 리스트에 저장하지 않고 `answer`에 바로 XOR(`^=`) 누적.

---

### 핵심 코드

<details>
<summary>핵심 코드 보기</summary>

```java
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

Arrays.sort(data, sortRule);

for (int i = row_begin; i <= row_end; i++) {
    int sum = 0;

    for (int val : data[i - 1]) {
        sum += val % i;
    }

    answer ^= sum;
}
```

- 문제 접근 방식 : 다중 조건 정렬 후 지정 범위의 나머지 합을 순차적으로 XOR 누적
- 핵심 아이디어 : `0 ^ X = X` 성질을 이용해 리스트 없이 `answer ^= sum`으로 바로 누적
- 주의 사항 : `col`, `row_begin`, `row_end`는 1부터 시작하므로 배열 접근 시 `-1` 보정 필요

</details>
