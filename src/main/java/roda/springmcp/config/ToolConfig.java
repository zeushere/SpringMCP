package roda.springmcp.config;

import java.util.List;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import roda.springmcp.SessionTools;

@Configuration
public class ToolCallback {

  @Bean
  public List<org.springframework.ai.tool.ToolCallback> springIOSessionTools(SessionTools sessionTools) {
    return List.of(ToolCallbacks.from(sessionTools));
  }
}
