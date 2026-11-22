### 문제 이름 : 주차 요금 계산

- **문제 사이트** : https://school.programmers.co.kr/learn/courses/30/lessons/92341
- **Level** : 2
- **알고리즘 유형** : 구현
- **시간복잡도** : O(N log N)

---

### 풀이

1. 시각 `"HH:MM"`을 분 단위 정수로 변환
2. `IN`이면 `inTime`에 입차 시각 저장
3. `OUT`이면 `inTime`에서 제거하면서 주차 시간을 `total`에 `merge`로 누적
4. 기록을 다 본 뒤 `inTime`에 남은 차는 23:59 출차로 계산해 누적
5. `TreeMap`인 `total`을 순회하며 차량번호 순으로 요금 계산

---

### 핵심 코드

<details>
<summary>핵심 코드 보기</summary>

```java
if (parts[2].equals("IN")) {

    inTime.put(car, time);
} else {

    // 출차한 차는 inTime에서 제거해 두어야 미출차 차량만 남음
    total.merge(car, time - inTime.remove(car), Integer::sum);
}
```

- `merge` -> key가 없으면 값 삽입, 있으면 `Integer::sum`으로 누적

</details>

### 후기

- 요금은 입출차마다가 아니라 누적 시간으로 한 번만 계산
- `TreeMap`을 써서 결과를 따로 정렬하지 않음
