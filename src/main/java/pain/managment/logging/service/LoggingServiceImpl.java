package pain.managment.logging.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pain.managment.logging.dto.LogEventDTO;
import pain.managment.logging.entity.LogEntry;
import pain.managment.logging.repository.LogEntryRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoggingServiceImpl implements LoggingService {

    private final LogEntryRepository logEntryRepository;

    @Override
    @Transactional
    public void processLogEvent(LogEventDTO logEvent) {
        try {
            LogEntry logEntry = LogEntry.builder()
                    .id(logEvent.getId() != null ? logEvent.getId() : UUID.randomUUID().toString())
                    .timestamp(logEvent.getTimestamp())
                    .className(logEvent.getClassName())
                    .methodName(logEvent.getMethodName())
                    .methodSignature(logEvent.getMethodSignature())
                    .arguments(logEvent.getArguments())
                    .durationMs(logEvent.getDurationMs())
                    .success(logEvent.getSuccess())
                    .errorMessage(logEvent.getErrorMessage())
                    .errorStackTrace(logEvent.getErrorStackTrace())
                    .userId(logEvent.getUserId())
                    .sessionId(logEvent.getSessionId())
                    .logCategory(logEvent.getLogCategory())
                    .logLevel(logEvent.getLevel())
                    .module(logEvent.getModule())
                    .traceId(logEvent.getTraceId())
                    .spanId(logEvent.getSpanId())
                    .build();
            logEntryRepository.save(logEntry);

            log.debug("Saved log entry: {} - {}", logEntry.getModule(), logEntry.getMethodName());
        } catch (Exception e) {
            log.error("Failed to process log event", e);
            throw e;
        }
    }

    @Override
    public List<LogEntry> getLogsByModule(String module, LocalDateTime from, LocalDateTime to) {
        return logEntryRepository.findByModuleAndTimestampBetween(module, from, to);
    }

    @Override
    public List<LogEntry> getLogsByLevel(String level, LocalDateTime from, LocalDateTime to) {
        if (from != null && to != null) {
            return logEntryRepository.findByLogLevelAndTimestampBetween(level, from, to);
        } else {
            // Если даты не указаны - вернуть ВСЕ логи этого уровня
            return logEntryRepository.findByLogLevel(level);
        }
    }

    @Override
    public List<LogEntry> getLogsByUserId(String userId, LocalDateTime from, LocalDateTime to) {
        return logEntryRepository.findByUserIdAndTimestampBetween(userId, from, to);
    }

    @Override
    @Transactional
    public void cleanOldLogs(int daysToKeep) {
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(daysToKeep);
        logEntryRepository.deleteByTimestampBefore(cutoffDate);
        log.info("Cleaned logs older than {} days", daysToKeep);
    }

    @Override
    public long countByLevel(String level) {
        return logEntryRepository.countByLogLevel(level);
    }

    @Override
    public List<LogEntry> getAllLogs(LocalDateTime from, LocalDateTime to) {
        if (from != null && to != null) {
            return logEntryRepository.findByTimestampBetween(from, to);
        } else {
            return logEntryRepository.findAll();
        }
    }

    @Override
    public List<LogEntry> findByLogLevel(String logLevel) {
        return logEntryRepository.findByLogLevel(logLevel);
    }
}
