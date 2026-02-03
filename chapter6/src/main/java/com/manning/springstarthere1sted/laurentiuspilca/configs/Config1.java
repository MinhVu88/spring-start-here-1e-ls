package com.manning.springstarthere1sted.laurentiuspilca.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.manning.springstarthere1sted.laurentiuspilca.aspects.LoggingAspect;
import com.manning.springstarthere1sted.laurentiuspilca.aspects.SecurityAspect;

@Configuration
@ComponentScan(basePackages = {"com.manning.springstarthere1sted.laurentiuspilca.services"})
@EnableAspectJAutoProxy
public class Config1 {
	@Bean
	public LoggingAspect loggingAspect() {
		return new LoggingAspect();
	}

	@Bean
	public SecurityAspect securityAspect() {
		return new SecurityAspect();
	}
}
