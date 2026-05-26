package manon.app.config;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.Ordered;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import java.io.IOException;
import java.security.Principal;
import java.util.UUID;
import static manon.util.Tools.Mdc.KEY_CORRELATION_ID;
import static manon.util.Tools.Mdc.KEY_URI;
import static manon.util.Tools.Mdc.KEY_USER;
import static manon.util.Tools.isBlank;

@Configuration
@Slf4j
public class FilterConfig {

    @Bean
    @Primary
    public FilterRegistrationBean<LoggingFilter> getFilterRegistrationBean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class LoggingFilter implements Filter {

        @Override
        public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void init(jakarta.servlet.FilterConfig arg) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void destroy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
