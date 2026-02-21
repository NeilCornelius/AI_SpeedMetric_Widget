package com.example.AISpeedMetric.controller;

import com.example.AISpeedMetric.Service.SpeedoMeterService;
import com.example.AISpeedMetric.model.BenchMarkResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/v1/api/speedometer")
public class SpeedoMeterController {
    private final SpeedoMeterService service;

    public SpeedoMeterController(SpeedoMeterService service){
        this.service = service;
    }

    @GetMapping("/run")
    public BenchMarkResult runBenchMark(@RequestParam String model, @RequestParam String prompt, @RequestHeader(value = "X-API-KEY") String userApiKey){
        return service.measure(model,prompt,userApiKey);
    }

    /* Redacted now since we are giving separate API keys
    @PostMapping("/heavyrun")
    public List<BenchMarkResult> testHeavyRun(@RequestParam String heavyPrompt, @RequestHeader(value = "X-API-KEY") String userApiKey){
        return List.of(
                service.measure("gemini",heavyPrompt,userApiKey),
                service.measure("groq",heavyPrompt,userApiKey),
                service.measure("ollama",heavyPrompt,userApiKey)
        );
    }*/
}
