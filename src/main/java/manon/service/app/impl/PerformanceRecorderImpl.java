package manon.service.app.impl;

import lombok.RequiredArgsConstructor;
import lombok.Synchronized;
import lombok.extern.slf4j.Slf4j;
import manon.model.app.MethodExecutionStats;
import manon.service.app.PerformanceRecorder;
import manon.util.VisibleForTesting;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import java.lang.reflect.Method;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import static java.lang.String.format;
import static java.util.Arrays.stream;
import static java.util.Collections.sort;
import static manon.app.Globals.Properties.ENABLE_PERFORMANCE_RECORDER;

@Aspect
@Service
@RequiredArgsConstructor
@Slf4j
@ConditionalOnProperty(name = ENABLE_PERFORMANCE_RECORDER)
public class PerformanceRecorderImpl implements PerformanceRecorder {

    private final Clock clock;

    private final Map<String, MethodExecutionStats> stats = new HashMap<>();

    /**
     * Collect execution time on every WS class methods.
     */
    @Around("execution(* manon..*WS.*(..))")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Synchronized
    public String getStats() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Collect statistics.
     * @param signature class and method signature.
     * @param execTime execution time.
     */
    @VisibleForTesting(where = "PerformanceRecorderTest")
    @Synchronized
    public void saveTime(String signature, long execTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double median(List<Long> v) {
        sort(v);
        int middle = v.size() / 2;
        if (v.size() % 2 == 1) {
            return v.get(middle);
        }
        return (v.get(middle - 1) + v.get(middle)) / 2.0;
    }
}
