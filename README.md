# 뉴스 기사 관리 REST API

HICC 2026 동계방학 프로젝트 대회 BE 개인과제 (홍민기)

뉴스 기사를 등록, 조회, 수정, 삭제하는 서버입니다.

## 사용 기술

- Java 25
- Spring Boot 4.2.1 (Spring Web, Spring Data JPA, Validation)
- H2 Database (파일 모드)
- Gradle

## 실행 방법

1. Java 25를 설치합니다.
2. 이 저장소를 내려받아 `build.gradle`이 있는 폴더에서 터미널을 엽니다.
3. 아래 명령으로 서버를 실행합니다.

Windows (PowerShell)

```powershell
.\gradlew.bat bootRun
```

macOS / Linux

```bash
./gradlew bootRun
```

4. `Started NewsApplication`이 나오면 브라우저에서 http://localhost:8080/api/articles 를 엽니다.

처음 실행하면 다음과 같이 나옵니다.

```json
{ "articles": [], "total": 0 }
```

## 데이터베이스

별도로 설치하거나 초기화할 것이 없습니다. 서버를 처음 실행하면 실행한 폴더 아래에 `data` 폴더가 생기고 테이블이 자동으로 만들어집니다. 파일에 저장하므로 서버를 다시 시작해도 데이터가 유지됩니다.

데이터를 모두 지우려면 서버를 끄고 `data` 폴더를 삭제합니다.

## API

| 메서드 | 경로 | 기능 | 성공 | 실패 |
| --- | --- | --- | --- | --- |
| GET | `/api/articles` | 전체 기사 목록 조회 (최신순) | 200 | |
| GET | `/api/articles/{id}` | 특정 기사 조회 | 200 | 404 |
| POST | `/api/articles` | 새로운 기사 등록 | 201 | 400 |
| PUT | `/api/articles/{id}` | 기존 기사 수정 | 200 | 400, 404 |
| DELETE | `/api/articles/{id}` | 기존 기사 삭제 | 204 | 404 |

등록과 수정 요청 예시

```json
{
  "title": "첫 기사",
  "content": "본문입니다.",
  "author": "홍민기",
  "category": "TECH"
}
```

`category`는 `TECH`, `SOCIETY`, `CULTURE` 중 하나입니다.

오류 응답 예시

```json
{
  "error": "ARTICLE_NOT_FOUND",
  "message": "해당 기사를 찾을 수 없습니다."
}
```

## 코드 구조

| 파일 | 역할 |
| --- | --- |
| `ArticleController` | 요청을 받고 응답을 보냄 |
| `ArticleService` | 등록, 조회, 수정, 삭제 처리 |
| `ArticleRepository` | DB에 저장하고 꺼냄 |
| `Article` | DB 테이블과 연결된 기사 |
| `ArticleRequest` | 요청으로 받는 값과 입력 조건 |
| `ArticleListResponse`, `ErrorResponse` | 목록 응답, 오류 응답 |
| `ArticleNotFoundException`, `GlobalExceptionHandler` | 없는 기사와 잘못된 입력을 404, 400으로 처리 |

## 테스트 결과

서버를 실행한 상태에서 과제로 제공된 `test_api.py`를 실행한 결과입니다.

![test_api.py 실행 결과](test-result.png)
