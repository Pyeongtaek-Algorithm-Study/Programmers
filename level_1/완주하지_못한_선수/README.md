# README.md

### 문제 이름 : 완주하지 못한 선수

- **문제 사이트** : https://school.programmers.co.kr/learn/courses/30/lessons/42576
- **Level** : 1
- **알고리즘 유형** : HashMap
- **시간복잡도** : O(n)
- **참고 링크** :

---

### 풀이

1. 참가자 이름별 인원수를 HashMap에 +1
2. 완주자 이름마다 -1
3. 값이 0이 아닌 이름이 완주하지 못한 선수
4. 동명이인이 있으므로 Set이 아닌 개수를 세는 HashMap 사용

---

### 핵심 코드

<details>
<summary>핵심 코드 보기</summary>

```java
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
```

- getOrDefault로 없는 이름은 0부터 시작
- 완주자만큼 차감하면 미완주자만 값이 남음

</details>

---

### 후기

- containsValue는 key를 알 수 없고 O(n)이라 부적합 → keySet 순회로 해결