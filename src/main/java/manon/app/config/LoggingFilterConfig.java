package manon.app.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.CommonsRequestLoggingFilter;
import static manon.app.Globals.Properties.ENABLE_WEB_REQUESTS_LOGGING;

@Configuration
public class LoggingFilterConfig {

    @ConditionalOnProperty(name = ENABLE_WEB_REQUESTS_LOGGING)
    @Bean
    public CommonsRequestLoggingFilter requestLoggingFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
