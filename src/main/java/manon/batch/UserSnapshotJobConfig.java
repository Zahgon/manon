package manon.batch;

import lombok.RequiredArgsConstructor;
import manon.app.Cfg;
import manon.batch.listener.ChunkFlushListener;
import manon.batch.listener.JobListener;
import manon.document.user.UserEntity;
import manon.document.user.UserSnapshotEntity;
import manon.document.user.UserStatsEntity;
import manon.mapper.user.UserMapper;
import manon.repository.user.UserRepository;
import manon.repository.user.UserSnapshotRepository;
import manon.service.user.UserSnapshotService;
import manon.service.user.UserStatsService;
import org.jetbrains.annotations.NotNull;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.data.RepositoryItemReader;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.PlatformTransactionManager;
import java.util.Collections;
import java.util.Map;

/**
 * Keep recent user snapshots, then create snapshot of all existing users.
 */
@Configuration
@RequiredArgsConstructor
public class UserSnapshotJobConfig {

    public static final String JOB_NAME = "userSnapshotJob";

    public static final String JOB_STEP0_KEEP_RECENT_NAME = "userSnapshotJobStepKeepRecent";

    public static final String JOB_STEP1_SNAPSHOT_NAME = "userSnapshotJobStepSnapshot";

    public static final String JOB_STEP2_STATS_NAME = "userSnapshotJobStepStats";

    private static final Map<String, Sort.Direction> SORT = Collections.singletonMap("id", Sort.Direction.ASC);

    private final Cfg cfg;

    private final JobRepository jobRepository;

    private final JobListener jobListener;

    private final ChunkFlushListener chunkFlushListener;

    private final UserRepository userRepository;

    private final UserSnapshotRepository userSnapshotRepository;

    private final UserSnapshotService userSnapshotService;

    private final UserStatsService userStatsService;

    private final PlatformTransactionManager platformTransactionManager;

    @Bean(JOB_NAME)
    Job userSnapshotJob() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // userSnapshotJobStepKeepRecent
    //
    public Step userSnapshotJobStepKeepRecent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class FlushTasklet implements Tasklet {

        @Override
        public RepeatStatus execute(@NotNull StepContribution contribution, @NotNull ChunkContext chunkContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    //
    // userSnapshotJobStepSnapshot
    //
    public Step userSnapshotJobStepSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RepositoryItemReader<UserEntity> reader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ItemProcessor<UserEntity, UserSnapshotEntity> processor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class UserItemProcessor implements ItemProcessor<UserEntity, UserSnapshotEntity> {

        @Override
        public UserSnapshotEntity process(@NotNull UserEntity item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public RepositoryItemWriter<UserSnapshotEntity> writer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    // userSnapshotJobStepStats
    //
    public Step userSnapshotJobStepStats() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class StatsTasklet implements Tasklet {

        @Override
        public RepeatStatus execute(@NotNull StepContribution contribution, @NotNull ChunkContext chunkContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
