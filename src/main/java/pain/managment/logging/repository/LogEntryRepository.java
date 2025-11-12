package pain.managment.logging.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import pain.managment.logging.entity.LogEntry;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LogEntryRepository extends MongoRepository<LogEntry, String> {
    List<LogEntry> findByModuleAndTimestampBetween(
            String module,
            LocalDateTime from,
            LocalDateTime to
    );

    List<LogEntry> findByLogLevelAndTimestampBetween(
            String level,
            LocalDateTime from,
            LocalDateTime to
    );

    List<LogEntry> findByUserIdAndTimestampBetween(
            String userId,
            LocalDateTime from,
            LocalDateTime to
    );

    // delete logs older than cutoffDate
    void deleteByTimestampBefore(LocalDateTime cutoffDate);

    long countByLogLevel(String level);

    List<LogEntry> findByTimestampBetween(
            LocalDateTime from,
            LocalDateTime to
    );

    List<LogEntry> findByLogLevel(String logLevel);
}
