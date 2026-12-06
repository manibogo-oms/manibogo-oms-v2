# OMS V2 로컬 시연 (H2)

기준 원본: `feature/shipping-read-page` / `d81e4e7cc91b89990e954d974fdce85aecd95af9`.

운영 계정·운영 DB·Redis·외부 주소 API를 사용하지 않고 실제 Spring Boot/Thymeleaf UI를 실행합니다. 가상 데이터와 화면 시연은 운영 실적을 증명하지 않습니다.

## 실행

JDK 17과 네트워크 연결(최초 Gradle/의존성 다운로드)이 필요합니다.

```sh
./gradlew -Pdemo clean bootRun --args='--spring.profiles.active=demo'
```

브라우저에서 `http://localhost:8080/login`을 열고 시연 전용 계정 `demo / demo1234`로 로그인합니다.

- 주문관리: `http://localhost:8080/v2/orders`
- 상품관리: `http://localhost:8080/v2/products`
- 배송조회: `http://localhost:8080/v2/logistics`

H2는 메모리 DB이므로 애플리케이션을 재시작하면 가상 데이터가 초기화됩니다. 시연 프로필에서만 `src/main/resources/demo-seed.sql`을 적재합니다. 외부 주소 클라이언트는 시연 빌드에서만 제외하고 대체 포트를 제공하며, 일반 빌드에는 영향을 주지 않습니다.

## 화면과 엑셀

가상 주문·상품·외부 옵션·배송별 조회 데이터는 모두 임의로 생성한 것입니다. 엑셀 업로드를 시연할 때는 `src/main/resources/static/js/excel.js`의 헤더와 시작 행에 맞춘 시연용 파일을 사용합니다.

실제 공개 애플리케이션 코드를 실행하는 것이며, 별도 작성한 정적 UI 목업과 구별됩니다. DB 스키마는 Hibernate가 H2에 생성하므로 운영 Flyway 스키마와 동일하다는 보장은 없습니다.
