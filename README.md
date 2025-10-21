1. Spring Initializr로 프로젝트 생성
    - Spring Actuator
    - Spring Web
2. build.gradle에 프로메테우스 의존성 추가
   - implementation("io.micrometer:micrometer-registry-prometheus")
3. application.yml에 프로메테우스 설정 추가
```yml
#application.yml
management:
  endpoints:
    web:
      exposure:
        include: health,info,prometheus
```