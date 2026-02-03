package com.manning.springstarthere1sted.laurentiuspilca.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.manning.springstarthere1sted.laurentiuspilca.services.CommentService0;

@Configuration
public class Config0 {
	@Bean
	public CommentService0 commentService0() {
		return new CommentService0();
	}
}
