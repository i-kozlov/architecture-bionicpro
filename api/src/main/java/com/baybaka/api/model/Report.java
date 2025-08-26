package com.baybaka.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Report {
    
    private Long id;
    
    private String userId;
    
    private String prosthesisId;
    
    private String reportType;
    
    private LocalDateTime periodStart;
    
    private LocalDateTime periodEnd;
    
    private String status;
    
    private String filePath;
    
    private String format;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    private Long fileSize;
}
