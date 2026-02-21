package com.example.AISpeedMetric.model;

public record BenchMarkResult(
    String model,
    long duration,
    long promptTokens,
    long completionTokens,
    String responsePreview
) {
    public double getTokensPerSecond(){
        return duration == 0 ? 0 : completionTokens / (duration/1000.0);
    }

}