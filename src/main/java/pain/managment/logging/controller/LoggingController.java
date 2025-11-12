package pain.managment.logging.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pain.managment.logging.entity.LogEntry;
import pain.managment.logging.service.LoggingService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class LoggingController {

    private final LoggingService loggingService;

    @GetMapping("/module/{module}")
    public ResponseEntity<List<LogEntry>> getLogsByModule(
            @PathVariable String module,
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        List<LogEntry> logs = loggingService.getLogsByModule(module, from, to);
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/level/{level}")
    public ResponseEntity<List<LogEntry>> getLogsByLevel(
            @PathVariable String level,
            @RequestParam(value = "startDate",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(value = "endDate",required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        List<LogEntry> logs = loggingService.getLogsByLevel(level, from, to);
        return ResponseEntity.ok(logs);
    }

    @GetMapping
    public ResponseEntity<List<LogEntry>> getAllLogs(
            @RequestParam(value = "startDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(value = "endDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        List<LogEntry> logs = loggingService.getAllLogs(from, to);
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<LogEntry>> getLogsByUserId(
            @PathVariable String userId,
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        List<LogEntry> logs = loggingService.getLogsByUserId(userId, from, to);
        return ResponseEntity.ok(logs);
    }

    @GetMapping("/stats/{level}")
    public ResponseEntity<Long> getCountByLevel(@PathVariable String level) {
        long count = loggingService.countByLevel(level);
        return ResponseEntity.ok(count);
    }

    @DeleteMapping("/clean")
    public ResponseEntity<String> cleanOldLogs(
            @RequestParam(defaultValue = "7") int daysToKeep
    ) {
        loggingService.cleanOldLogs(daysToKeep);
        return ResponseEntity.ok("Old logs cleaned successfully");
    }
}
