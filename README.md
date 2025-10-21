# 개요
Spring Boot 애플리케이션에서 Prometheus와 Grafana를 사용하여 메트릭을 수집하고 시각화하는 방법에 대한 가이드입니다.
# 도커
- Prometheus: spring acutuator에서 제공하는 메트릭을 수집
- Grafana: Prometheus에서 수집한 메트릭을 시각화
# 실행방법
- Spring Boot 애플리케이션 실행
- http://localhost:8080/first, http://localhost:8080/second 엔드포인트 임의의 횟수 호출
- 도커 컴포즈로 Prometheus와 Grafana 실행
  ```bash
  docker-compose up -d
  ```
- localhost:3000으로 접속
- admin/admin으로 로그인
- Prometheus Datasource 추가
  ![이미지](https://ibb.co/8nPLtRB4)
  ![이미지](https://ibb.co/v2YZXXB)
- 대시보드 생성
  ![이미지](https://ibb.co/BH259kQf)

- Add Visualization 클릭
- Datasource로 Prometheus선택
- Metric으로 http_server_Requests_seconds_count 선택
- Label Filters에 uri != /actuator/prometheus 추가
- +Operation 버튼 클릭 후 Range functions에 increase 함수 선택
- Range를 1m으로 변경
- Save Dashboard 버튼을 클릭하여 저장
  ![이미지](https://ibb.co/cSRTxmwG)
# 커밋로그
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
4. 더미 엔드포인트를 컨트롤러에 등록
    ```kotlin
    @RestController
    class Controller {
        @GetMapping("/first")
        fun firstEndpoint(): String {
            return "Hello from the first endpoint!"
        }
        @GetMapping("/second")
        fun secondEndpoint(): String {
            return "Hello from the second endpoint!"
        }
    }
    ```
5. Spring의 메트릭 수집을 위한 prometheus.yml 작성
    ```yml
   global:
    scrape_interval: 15s
    
    scrape_configs:
    - job_name: prometheus
      metrics_path: '/actuator/prometheus'
      static_configs:
        - targets: ['host.docker.internal:8080']
    ```
6. 도커 컴포즈로 Prometheus와 Grafana 컨테이너 생성
   ```yml
    services:
      prometheus:
        image: prom/prometheus
        container_name: prometheus
        volumes:
          - ./prometheus.yml:/etc/prometheus/prometheus.yml
          - prometheus_data:/prometheus
        ports:
          - "9090:9090"
        restart: unless-stopped
      grafana:
        image: grafana/grafana
        container_name: grafana
        ports:
          - "3000:3000"
        restart: unless-stopped
    
    volumes:
      prometheus_data:
   ```
7. Grafana로 접속하여 Prometheus Datasource 추가
   - localhost:3000으로 접속
   - admin/admin으로 로그인
   - Prometheus Datasource 추가
      ![이미지](https://ibb.co/8nPLtRB4)
      ![이미지](https://ibb.co/v2YZXXB)
   - 대시보드 생성
      ![이미지](https://ibb.co/BH259kQf)
   
   - Add Visualization 클릭
     - Datasource로 Prometheus선택
     - Metric으로 http_server_Requests_seconds_count 선택
     - Label Filters에 uri != /actuator/prometheus 추가
     - +Operation 버튼 클릭 후 Range functions에 increase 함수 선택
     - Range를 1m으로 변경
     - Save Dashboard 버튼을 클릭하여 저장
     ![이미지](https://ibb.co/cSRTxmwG)