# SPRING_BOOT

2026년 2학기 자바웹프로그래밍(2) · **최종 정리 (2~13주차)** · 20221400 이민주

스프링 부트를 이용해 개인 포트폴리오 및 게시판·실시간 선착순 신청 웹사이트를 제작하는 프로젝트입니다.


| 구분 | 사용 기술 |
|---|---|
| 언어 · 프레임워크 | Java 25, Spring Boot 4.1, Spring Security 7, Spring WebSocket (STOMP) |
| 화면 | Thymeleaf, Bootstrap 5 (TemplateMo First Portfolio) |
| 데이터베이스 | MySQL 8.4 (Docker), Spring Data JPA (Hibernate) |
| 도구 | VS Code, Postman, GitHub |

---

## 주차별 진행 내용

### 2주차 - 스프링 부트 개발환경, 테스트 완료
[index.html : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/resources/templates/index.html)


### 3주차 - 포트폴리오 작성하기 완료
[index.html : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/resources/templates/index.html)


### 4주차 - 데이터베이스 수정 완료
[testdb.html : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/resources/templates/testdb.html)


### 5주차 - 로그인/로그아웃, 암호화 완료
[SecurityConfig.java : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/java/com/example/demo/config/SecurityConfig.java)


### 6주차 - 권한(ROLE) 접근 제어, 관리자 페이지 분리 완료
[AdminController.java : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/java/com/example/demo/controller/AdminController.java)


### 7주차 - 회원 관리 REST API(JSON) 완료
[AdminApiController.java : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/java/com/example/demo/controller/AdminApiController.java)


### 9주차 - 게시판 CRUD와 본인 확인, 조회수와 내가 쓴 글 모아 보기 완료
[BoardController.java : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/java/com/example/demo/controller/BoardController.java)


### 10주차 - 페이징·검색·댓글, 내가 쓴 글 페이징 및 작성자 검색 완료
[BoardController.java : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/java/com/example/demo/controller/BoardController.java)

### 11주차 - 모집글·포스터 업로드, 신청 바구니·트랜잭션 완료
[CartController.java : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/java/com/example/demo/controller/CartController.java)

### 12주차 - WebSocket 실시간 알림 완료
[EnrollmentService.java : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/java/com/example/demo/model/service/EnrollmentService.java)

### 13주차 - 동시성 제어와 선착순 신청, 중복 방지 완료
[EnrollmentApiController.java : 실행/수정 완료](https://github.com/minju806/SPRING_BOOT_20221400/blob/main/demo/src/main/java/com/example/demo/controller/EnrollmentApiController.java)

---

## 시험 대비 핵심 정리

### [중간 범위 : 2 ~ 7주차]

**스프링 부트 기본 (2주차)**
- 스프링 프레임워크(2004) : XML 설정이 많아 진입 장벽 높음 → 스프링 부트(2014) : 자동 설정 · 내장 톰캣 · 자동 리로드
- 국내 공공기관은 스프링 기반 **전자정부 표준 프레임워크(eGov)** 사용
- 톰캣 = 내장 **WAS**, 스프링 컨테이너 = 자바 객체(빈) 생성 · 관리, **의존성 주입(DI, `@Autowired`)**
- 요청 흐름 : URL 요청 → **DispatcherServlet**(프론트 컨트롤러) → Controller → Model → Thymeleaf 가 HTML 렌더링 → 응답
- **MVC** : Model(데이터) · View(화면, Thymeleaf) · Controller(흐름 제어)
- JVM : 바이트코드 실행 → 플랫폼 독립성, GC 로 메모리 자동 관리

**Thymeleaf 문법 (매주 업데이트)**
| 문법 | 의미 | 주차 |
|---|---|---|
| `xmlns:th="http://www.thymeleaf.org"` | 선언 | 2 |
| `th:text="${data}"` | 변수 출력 | 2 |
| `th:href="@{/css/...}"`, `th:src` | URL (컨텍스트 경로 자동 반영) | 3 |
| `th:each="user : ${users}"` | 반복 | 4 |
| `th:action="@{/login}"` | 폼 전송 + CSRF 토큰 자동 삽입 | 5 |
| `sec:authorize="isAuthenticated()"` | 로그인 상태에 따라 보이기 / 숨기기 | 5 |
| `sec:authentication="name"` | 로그인 아이디 출력 | 5 |
| `sec:authorize="hasRole('ADMIN')"` | 권한별 메뉴 | 6 |

**포트폴리오 작성 및 정적 리소스 (3주차)**
- 정적 리소스 경로 : CSS · JS · 이미지 파일은 `src/main/resources/static/` 하위에 배치 (웹 루트 `/` 경로로 매핑)
- Thymeleaf URL 표현식 `@{...}` : `th:href="@{/css/...}"`, `th:src="@{/images/...}"` 사용 시 컨텍스트 경로(Context Path)를 자동 반영
- 정적 HTML 템플릿(Bootstrap 5)을 `templates/index.html` 로 옮기고, Controller 의 `Model` 데이터를 `th:text` 로 바인딩해 동적 화면으로 전환

**JPA (4주차)**
- ORM : 객체(클래스) ↔ 테이블 매핑, SQL 을 직접 쓰지 않고 메서드로 DB 제어
- JPA(표준) → **Hibernate**(대표 구현체), 엔티티 매니저가 영속성 컨텍스트 관리
- `@Entity`, `@Table`, `@Id`, `@GeneratedValue(IDENTITY)`, `@Column`, Lombok `@Data`
- 메서드 이름 규칙으로 SQL 자동 생성 : `findByUsername`, `existsByUsername`, `findBy…Containing…Or…Containing`
- `save()` : id 없으면 INSERT, 있으면 UPDATE

**보안 트렌드 (5~6주차)**
- OWASP Top 10 (2025) : **A01 접근 제어 실패**, A07 인증 실패
- 접근 제어 실패 예 : `/admin` 주소 노출, 번호만 바꿔 남의 정보 조회(**IDOR**), 요청 조작으로 **권한 상승**
- **화면에서 숨기는 것은 보안이 아니다** → 요청마다 서버에서 권한 검사
- 권한 모델 : **RBAC**(역할 기반, 실습) / ABAC(속성 기반), **최소 권한 원칙**
- 로그인 방식 : 세션(실습, `JSESSIONID`) → 토큰(JWT) → 소셜 로그인(OAuth2) → 패스키
- Spring Security 는 **필터 체인** : 요청이 컨트롤러에 도착하기 전에 검사 (CsrfFilter, UsernamePasswordAuthenticationFilter, LogoutFilter, AuthorizationFilter …)
- CSRF : 다른 사이트가 내 쿠키로 몰래 POST 하는 공격 → 폼에 토큰
- Basic 인증 = `아이디:비밀번호` 를 **Base64** 로 변환 (암호화 아님 → 실서비스는 HTTPS 필수)

**접근 제어 3단계 (6주차)**
| 단계 | 방법 | 역할 |
|---|---|---|
| ① 화면 | `sec:authorize` | 보이기 / 숨기기만 (보안 X) |
| ② URL | `.requestMatchers("/admin/**").hasRole("ADMIN")` | 1차 잠금, 컨트롤러 도착 전 차단 |
| ③ 메서드 | `@PreAuthorize("hasRole('ADMIN')")` + `@EnableMethodSecurity` | 2차 잠금, 서비스 메서드 실행 직전 차단 |

- ②가 있는데 ③도 쓰는 이유 : URL 패턴 오타, 규칙 순서 실수, 같은 기능을 새 URL(API)에서 호출하는 경우 대비 → **이중 잠금**

**웹 구조 (7주차)**
- SSR (지금까지) : 서버가 Thymeleaf 로 HTML 완성 → 브라우저는 출력만
- CSR (7주차) : 서버는 JSON 데이터만, 화면은 JavaScript(React · Vue 등)가 그림
- 계층 : Controller(요청/응답) → Service(로직) → Repository(DB 접근) → Entity(테이블)

**인증 · 인가**
| 구분 | 인증 (Authentication) | 인가 (Authorization) |
|---|---|---|
| 질문 | 너 누구야? | 너 이거 해도 돼? |
| 예 | 로그인 | ROLE 확인 |
| 실패 | 401 (API) / 로그인 화면 302 (화면) | 403 |

- `hasRole("ADMIN")` 은 내부적으로 `ROLE_ADMIN` 과 비교 (직접 `ROLE_` 붙이면 오류)
- URL 규칙은 **위에서부터 순서대로**, `anyRequest()` 는 항상 마지막
- 권한이 바뀐 회원은 **다시 로그인**해야 새 권한이 적용됨

**비밀번호 보안**
- 암호화(복호화 가능) vs 해시(되돌릴 수 없음) → 비밀번호는 해시
- BCrypt : 매번 랜덤 솔트 + 일부러 느린 연산 → 같은 비밀번호도 다른 값
- 비교는 `matches()` (시큐리티가 자동 처리)

**DTO 3종 비교**
| 구분 | Member (엔티티) | MemberForm (요청) | MemberResponse (응답) |
|---|---|---|---|
| 방향 | DB ↔ 서버 | 사용자 → 서버 | 서버 → 사용자 |
| 빠진 값 | 없음 | role | password |
| 막는 공격 | — | 권한 조작 | 정보 노출 |

**REST · 상태 코드**
| 할 일 | 메서드 · 주소 | 성공 코드 |
|---|---|---|
| 목록 | GET /api/admin/members | 200 |
| 1명 | GET /api/admin/members/{id} | 200 (없으면 404) |
| 등록 | POST /api/admin/members | 201 + Location |
| 권한 변경 | PATCH /api/admin/members/{id}/role | 200 |
| 삭제 | DELETE /api/admin/members/{id} | 204 |

- 400 : 요청 내용 잘못됨 / 401 : 누구인지 모름 / 403 : 권한 없음 / 404 : 대상 없음
- `@RequestBody` : JSON 본문 → 자바 객체, `@PathVariable` : 주소 속 값, `@RequestParam` : `?key=value`
- CSRF : 화면 폼은 `th:action` 으로 토큰 자동 삽입, JSON API(`/api/**`)는 검사 제외

---

### [기말 범위 : 9 ~ 13주차]

**게시판 CRUD와 본인 확인 (9주차)**
- 영속성 컨텍스트와 변경 감지(Dirty Checking) : 트랜잭션 시작 시 조회한 엔티티의 최초 상태를 **스냅샷**으로 보관 → 커밋 시점(`flush`)에 현재 필드와 비교해 변경된 컬럼만 자동으로 `UPDATE` 실행 (`save()` 재호출 불필요)
- `@Transactional(readOnly = true)` : 스냅샷 생성 및 `flush` 생략으로 조회 성능 최적화. 단, 상세 조회 시 조회수(`viewCount`) 증가처럼 DB 수정이 일어나면 반드시 `@Transactional` (`readOnly = false`) 사용
- PRG 패턴 (Post - Redirect - Get) : 등록/수정/삭제(`POST`) 후 뷰를 바로 반환하지 않고 `redirect:` 응답 → 새로고침(F5) 시 폼 중복 전송 방지
- 연관관계 지연 로딩(`@ManyToOne(fetch = FetchType.LAZY)`) : 게시글 조회 시 작성자(`Member`)는 프록시 객체로 두고, 실제 작성자 필드에 접근할 때만 `SELECT` 실행
- 본인 확인(인가 검증) : 화면(`sec:authentication`)에서 버튼만 숨기면 URL 직접 호출로 우회 가능 → 반드시 **Service 계층**에서 작성자와 로그인 사용자 일치 여부 검증

**페이징 · 검색 · 댓글 (10주차)**
- 페이징 (`Pageable` & `Page<T>`) : 컨트롤러에서 `@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC)`로 파라미터 수신 (페이지 번호는 **0부터 시작**)
- `Page<T>` 주요 메서드 : `getContent()`(데이터 목록), `getTotalPages()`(전체 페이지 수), `getTotalElements()`(전체 건수), `getNumber()`(현재 페이지 번호), `hasPrevious()` / `hasNext()`
- 검색 + 페이징 유지 : 페이지 이동 링크(`th:href`)에 `page` 뿐만 아니라 `keyword`, `searchType` 파라미터를 함께 넘겨야 2페이지 이동 시 검색 조건이 풀리지 않음
- N+1 문제와 해결 : 게시글 목록 1번 조회 후 각 게시글의 작성자를 건마다 조회하는 현상 → `@EntityGraph(attributePaths = {"member"})` 또는 JPQL `JOIN FETCH` 로 한 번에 조회
- 댓글(`Comment`) 연관관계 : 게시글 삭제 시 하위 댓글도 함께 정리되도록 `@OneToMany(mappedBy = "board", cascade = CascadeType.REMOVE, orphanRemoval = true)` 활용

**파일 업로드, 신청 바구니와 트랜잭션 (11주차)**
- 포스터/파일 업로드 : `MultipartFile` 로 수신, 파일명 충돌 방지를 위해 `UUID.randomUUID()` 접두사 부여 후 외부 디렉터리에 저장, `WebMvcConfigurer.addResourceHandlers()` 로 업로드 경로를 웹 URL(`/uploads/**`)에 매핑
- 트랜잭션(`@Transactional`)과 원자성(Atomicity) : 바구니에 담긴 여러 항목을 한 번에 신청할 때 **모두 성공하거나 모두 실패(All or Nothing)** 해야 함
- 롤백 규칙 : `RuntimeException` 등 **언체크 예외** 발생 시 자동 롤백, 체크 예외(`IOException` 등)는 기본적으로 롤백되지 않으므로 필요 시 `rollbackFor` 지정
- 연습문제 핵심 : 신청 취소 시 상태 변경 + 잔여 정원(`currentCount`) 복구를 하나의 트랜잭션으로 처리 / 이미 신청자가 존재하는 모집글은 삭제를 차단하는 방어 로직 구현

**WebSocket 실시간 알림 (12주차)**
- HTTP vs WebSocket : HTTP는 요청이 있어야 응답하는 단방향 통신(폴링 시 부하 증가) → WebSocket은 연결 유지 기반의 **양방향 전이중(Full-Duplex)** 실시간 통신
- STOMP 프로토콜과 브로커 구조
| 경로 / 어노테이션 | 역할 |
|---|---|
| `/ws` (`registerStompEndpoints`) | 클라이언트가 최초 WebSocket 연결을 맺는 엔드포인트 (SockJS fallback 지원) |
| `/app` (`setApplicationDestinationPrefixes`) | 클라이언트가 서버 컨트롤러(`@MessageMapping`)로 메시지를 보낼 때 붙이는 접두사 |
| `/topic` (`enableSimpleBroker`) | 다수 구독자에게 브로드캐스트(1:N) 발행 경로 |
| `/queue`, `/user` (`setUserDestinationPrefix`) | 특정 사용자 1명에게 개인 알림(1:1) 전송 경로 (`convertAndSendToUser`) |
- `@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)` : DB 트랜잭션이 **완전히 커밋된 이후**에만 WebSocket 알림 발송 → 롤백되었는데 알림만 먼저 전송되는 **유령 알림** 방지

**동시성 제어와 선착순 신청 (13주차)**
- 경쟁 상태(Race Condition) : 여러 스레드가 동시에 `현재 인원 < 정원` 조건을 확인(Check)하고 인원을 증가(Act)시키면서 정원을 초과해 신청되는 현상
- 잠금 기법 비교
| 구분 | 낙관적 잠금 (Optimistic Lock) | 비관적 잠금 (Pessimistic Lock) |
|---|---|---|
| 방식 | 충돌이 드물다고 가정, `@Version` 컬럼으로 수정 시점 버전 비교 | 충돌이 잦다고 가정, DB 행(Row)에 배타적 잠금(`SELECT ... FOR UPDATE`) |
| 구현 | 엔티티에 `@Version private Long version;` | 리포지토리에 `@Lock(LockModeType.PESSIMISTIC_WRITE)` |
| 특징 | 충돌 시 예외 발생 → 재시도 로직 필요 | 선착순처럼 경합이 심한 환경에서 정원 초과 없이 정확한 처리 보장 |
- 스냅숏 읽기(Repeatable Read) 주의 : 잠금 없이 일반 `SELECT`로 먼저 조회한 뒤 잠금을 걸면 트랜잭션 시작 시점의 과거 스냅숏을 읽을 수 있음 → 처음 조회부터 **비관적 잠금 쿼리**로 직접 조회
- 중복 신청 방어 & 교착 상태(Deadlock) 방지
  - DB 테이블에 `@UniqueConstraint(columnNames = {"member_id", "program_id"})` 를 걸어 동시 요청 시 동일 회원의 중복 신청을 최후 방어선에서 차단
  - 바구니에서 여러 모집글을 동시에 잠글 때 스레드마다 잠금 획득 순서가 다르면 교착 상태(Deadlock) 발생 → `TreeSet` 등으로 대상 ID를 **오름차순 정렬**해 모든 요청이 같은 순서로 잠금을 획득하도록 통일

---

## 문제 해결 기록

**1. 서버가 안 뜸 : `Communications link failure` / `Connection refused`**
- 원인 : MySQL 을 Docker 로 설치했는데 Docker Desktop 이 꺼져 있어서 DB 서버가 없었음
- 해결 : Docker Desktop 실행 → `docker start mysql` → `HikariPool-1 - Start completed` 확인
- 배운 점 : 로그의 맨 아래 `Caused by` 가 진짜 원인. `Unable to determine Dialect` 는 DB 연결 실패의 결과일 뿐

**2. `SecurityConfig` 컴파일 오류**
- 원인 : `.logout(...)` 끝의 `;` 를 지우지 않고 `.rememberMe(...)` 를 이어 붙임
- 해결 : 메서드 체인은 마지막 설정에만 `;`

**3. 파일을 넣었는데 화면이 안 나옴**
- 원인 : 같은 이름 파일이 있어서 `members-api_1.html` 처럼 이름이 자동 변경됨
- 해결 : 컨트롤러가 반환하는 이름과 템플릿 파일 이름을 정확히 일치시킴

**4. Postman 으로 `/api/me` 요청 시 JSON 대신 로그인 화면 HTML**
- 원인 : Postman 은 브라우저와 달리 세션 쿠키가 없어 로그인 안 한 요청으로 처리됨
- 해결 : `httpBasic()` 추가 + `/api/` 요청은 401 로 응답하도록 설정

**5. 자주 나는 시큐리티 오류 (수업 자료 정리)**
| 증상 | 원인 → 해결 |
|---|---|
| 메인 디자인 깨짐 | `/css/**` 등 `permitAll` 누락 |
| 로그인 화면 무한 이동 | `/login` `permitAll` 누락 |
| 가입 · 로그인 시 403 | `action=` → `th:action` (CSRF 토큰) |
| `ROLE_ADMIN should not start with ROLE_` | `hasRole("ROLE_ADMIN")` → `hasRole("ADMIN")` |
| `Can't configure requestMatchers after anyRequest` | `anyRequest()` 를 맨 아래로 |
| USER 도 `@PreAuthorize` 메서드 실행됨 | `@EnableMethodSecurity` 누락 |
| SQL 로 ADMIN 줬는데 메뉴 안 보임 | 다시 로그인 (세션 권한) |

**6. DB 비밀번호 GitHub 노출 위험**
- 해결 : `application-secret.properties` 로 분리 + `.gitignore` 등록, 커밋 전 변경 목록 확인 습관

**7. 게시글 상세 조회 시 조회수(`viewCount`)가 올라가지 않는 문제 (9주차)**
- 원인 : 서비스 클래스 상단의 `@Transactional(readOnly = true)` 가 그대로 적용되어 변경 감지(Dirty Checking)와 `flush` 가 생략됨
- 해결 : 조회수 증가가 일어나는 상세 조회 메서드에만 `@Transactional` (`readOnly = false`) 을 재선언해 DB 반영

**8. 선착순 동시 요청 시 정원 초과 및 교착 상태(Deadlock) 위험 (13주차)**
- 원인 : 일반 `SELECT` 후 정원을 증가시키면 스냅숏 읽기와 경쟁 상태로 정원을 초과하고, 다중 항목 잠금 시 ID 순서가 다르면 교착 상태 발생
- 해결 : 조회 단계부터 `PESSIMISTIC_WRITE` 잠금을 걸고, 신청 대상 ID를 `TreeSet` 으로 오름차순 정렬해 잠금 순서를 통일 + DB 유니크 제약조건으로 중복 신청 차단

---

## 느낀 점

4학년으로 졸업 작품(지원사업 공고를 분석하는 AI 플랫폼, CLUE)을 개발하고 전시까지 마무리한 과정에서 이 수업을 듣다 보니, 매주 배운 내용이 실제 서비스에서 고민하던 문제들과 계속 겹쳤습니다. 학기 초에는 로그인·권한·REST API처럼 서비스의 뼈대를 안전하게 세우는 법을 익혔다면, 학기 말에는 여러 사용자가 동시에 몰리는 상황에서도 데이터가 꼬이지 않게 지키는 법까지 확장해 배울 수 있었습니다.

전반기에서 가장 기억에 남는 건 6주차 보안 구멍 실험입니다. 관리자 메뉴만 화면에서 숨겨 두면 일반 회원도 주소를 직접 입력해 자기 권한을 ADMIN으로 올릴 수 있다는 걸 직접 해 보고 나서, "화면에서 숨기는 것은 보안이 아니다"라는 말이 확실히 와닿았습니다. 이 경험 덕분에 졸작 API를 수정할 때도 URL 잠금과 서비스 메서드 잠금을 이중으로 두고, 응답에는 꼭 필요한 값만 내보내는 원칙을 적용할 수 있었습니다.

후반기에서는 '혼자 테스트할 때는 잘 돌아가는 코드'가 실제 운영 환경에서는 왜 위험해질 수 있는지 체감했습니다. 특히 DB 트랜잭션이 완전히 커밋된 이후에만 실시간 알림을 보내는 `AFTER_COMMIT` 처리로 롤백된 작업의 '유령 알림'을 막고, 선착순 신청에서 여러 요청이 동시에 몰릴 때 잠금 순서를 `TreeSet`으로 통일해 문제를 해결한 과정이 기억에 남습니다. 단순히 기능을 구현하는 수준을 넘어, 예외 상황과 동시성 충돌까지 미리 설계해야 한다는 점을 배웠습니다.

또 하나는 문제를 푸는 습관입니다. 4주차 실습 때 서버가 계속 안 떠서 당황했는데, 로그 맨 아래 `Caused by`를 따라가 보니 원인은 코드가 아니라 꺼져 있던 Docker였습니다. 에러 메시지를 보고 겁먹지 않고 원인을 끝까지 추적하는 습관을 들인 덕분에, 후반기에 트랜잭션이나 잠금 관련 문제를 마주했을 때도 원인을 차분히 찾아 해결할 수 있었습니다.

2주차 개발환경 세팅부터 13주차 동시성 제어까지 매주 GitHub에 정리해 온 이 내용들은 한 학기 과제를 넘어, 앞으로 새로운 개발을 할 때도 꺼내 볼 참고 자료가 될 것 같습니다.