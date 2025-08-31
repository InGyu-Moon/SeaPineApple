package com.pinapple.testservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@Slf4j
public class TestController {
	private final MeterRegistry meterRegistry;

	@GetMapping("/test")
	public String hello(@RequestParam(defaultValue = "world") String name) {
		// 커스텀 카운터 예시
		meterRegistry.counter("hello.requests", "name", name).increment();

		log.info("hello endpoint called with name={}", name); // 로그에 traceId/spanId 포함(obs-starter의 logback 패턴)
		return "hello " + name;
	}
}
