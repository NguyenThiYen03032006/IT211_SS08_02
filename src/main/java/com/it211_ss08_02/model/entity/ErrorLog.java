package com.it211_ss08_02.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "error_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "log_timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "method_name", nullable = false)
    private String methodName;

    @Column(name = "exception_message", nullable = false, length = 1000)
    private String exceptionMessage;
}


