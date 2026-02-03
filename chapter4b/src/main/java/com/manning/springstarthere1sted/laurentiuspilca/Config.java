package com.manning.springstarthere1sted.laurentiuspilca;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {
  "com.manning.springstarthere1sted.laurentiuspilca.services",
  "com.manning.springstarthere1sted.laurentiuspilca.repositories",
  "com.manning.springstarthere1sted.laurentiuspilca.proxies"
})
public class Config {}
