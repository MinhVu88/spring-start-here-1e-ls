package com.manning.springstarthere1e.laurentiuspilca;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {
  "com.manning.springstarthere1e.laurentiuspilca.services",
  "com.manning.springstarthere1e.laurentiuspilca.repositories",
  "com.manning.springstarthere1e.laurentiuspilca.proxies"
})
public class Config {}
