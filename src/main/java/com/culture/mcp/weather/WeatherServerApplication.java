package com.culture.mcp.weather;

import com.culture.mcp.weather.service.WeatherService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WeatherServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(WeatherServerApplication.class, args);
	}

	@Bean
	public ToolCallbackProvider tools(WeatherService weatherService) {
		return MethodToolCallbackProvider.builder()
				.toolObjects(weatherService)
				.build();
	}

}
