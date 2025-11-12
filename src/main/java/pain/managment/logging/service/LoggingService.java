package pain.managment.logging.service;

import pain.managment.logging.dto.LogEventDTO;
import pain.managment.logging.entity.LogEntry;

import java.time.LocalDateTime;
import java.util.List;

public interface LoggingService {

    void processLogEvent(LogEventDTO logEvent);

    List<LogEntry> getLogsByModule(String module, LocalDateTime from, LocalDateTime to);

    List<LogEntry> getLogsByLevel(String level, LocalDateTime from, LocalDateTime to);

    List<LogEntry> getLogsByUserId(String userId, LocalDateTime from, LocalDateTime to);

    void cleanOldLogs(int daysToKeep);

    long countByLevel(String level);

    List<LogEntry> getAllLogs(LocalDateTime from, LocalDateTime to);

    List<LogEntry> findByLogLevel(String logLevel);
}
