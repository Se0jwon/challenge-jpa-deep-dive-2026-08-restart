# JPA 미션용 실습 저장소

챌린지가 제공하는 H2 기반 Todo 도메인에서 매주 영속성 컨텍스트·매핑·조회 성능 문제를 재현하고 개선합니다. 이 저장소는 교재나 강의가 아니라 미션을 실행하고 증거를 남기는 작업 환경입니다.

주차별 요구사항과 근거형 질문은 [`missions/README.md`](missions/README.md)에 있습니다. 실험 코드, 회귀 테스트, SQL 로그와 질문 답변을 매주 하나의 PR에 함께 제출합니다.

```bash
mvn spring-boot:run
mvn test
```

테스트 프로필에는 Hibernate Statistics와 `StatementInspector` 기반 SQL 관측 도구가 준비되어 있습니다. 실험을 시작하기 직전에 `JpaObservation.reset()`을 호출하면 fixture INSERT와 1차 캐시가 측정값을 오염하는 일을 줄일 수 있습니다.

QueryDSL 5.1.0 Jakarta annotation processor도 설정되어 있습니다. `mvn test`를 실행하면 `target/generated-sources/annotations`에 `QTodo` 같은 Q 타입을 생성하고 컴파일합니다.

매 미션은 같은 프로젝트에 누적하며 `evidence/<module>__<mission>.md`에 실행 결과, 선택 근거와 질문 답변을 남깁니다. 자동 리뷰에서 보완 요청을 받은 경우에만 같은 파일에 `리뷰 반영` 항목을 추가하고 같은 PR에 수정 커밋을 push합니다.
