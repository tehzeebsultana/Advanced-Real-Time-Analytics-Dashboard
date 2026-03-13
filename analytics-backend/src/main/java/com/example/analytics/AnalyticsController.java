
package com.example.analytics;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.Duration;

@RestController
@RequestMapping("/api/metrics")
public class AnalyticsController {

    @GetMapping("/stream")
    public Flux<String> streamMetrics(){
        return Flux.interval(Duration.ofSeconds(1))
                .map(i -> "Metric value: " + i);
    }

    @GetMapping("/predict")
    public Mono<String> predict(){
        return Mono.just("Predicted trend: Increasing traffic");
    }
}
