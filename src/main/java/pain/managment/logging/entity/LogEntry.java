package pain.managment.logging.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;


@Document(collection = "log_entries")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogEntry {
    @Id
    private String id;
    @Indexed
    private LocalDateTime timestamp;
    //method info
    private String className;
    private String methodName;
    private String methodSignature;
    //call params
    private String arguments;
    //Execution res
    private Long durationMs;
    private Boolean success;
    private String errorMessage;
    private String errorStackTrace;
    // Execution context
    private String userId;
    private String sessionId;
    //log category
    @Indexed
    private String logCategory;//INFO,WARN,ERROR
    @Indexed
    private String logLevel;//INFO,WARN,ERROR
    @Indexed
    private String module;// nurse,doctor,anesthesiologist...
    //Tracing (distributed tracing)
    private String traceId;
    private String spanId;
}

