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