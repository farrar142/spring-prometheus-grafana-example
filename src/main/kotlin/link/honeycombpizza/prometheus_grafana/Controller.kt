package link.honeycombpizza.prometheus_grafana

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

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