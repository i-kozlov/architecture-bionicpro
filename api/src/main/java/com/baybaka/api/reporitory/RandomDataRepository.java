package com.baybaka.api.reporitory;

import com.baybaka.api.model.Report;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

@Repository
public class RandomDataRepository {
    
    private final Random random = new Random();
    
    public List<Report> generateRandomReports(int count) {
        List<Report> reports = new ArrayList<>();
        
        for (int i = 0; i < count; i++) {
            reports.add(generateRandomReport((long) (i + 1)));
        }
        
        return reports;
    }
    
    public Report generateRandomReport(Long id) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime periodStart = now.minusDays(random.nextInt(30) + 1);
        LocalDateTime periodEnd = periodStart.plusDays(random.nextInt(7) + 1);
        
        return Report.builder()
                .id(id)
                .userId("user_" + ThreadLocalRandom.current().nextInt(1000, 9999))
                .prosthesisId("prosthesis_" + ThreadLocalRandom.current().nextInt(100, 999))
                .reportType(getRandomReportType())
                .periodStart(periodStart)
                .periodEnd(periodEnd)
                .status(getRandomStatus())
                .filePath(generateRandomFilePath())
                .format(getRandomFormat())
                .createdAt(now.minusHours(random.nextInt(24)))
                .updatedAt(now.minusMinutes(random.nextInt(60)))
                .fileSize(ThreadLocalRandom.current().nextLong(1024, 10485760))
                .build();
    }
    
    private String getRandomReportType() {
        String[] types = {"MUSCLE_SIGNALS", "PROSTHESIS_MOVEMENTS", "BATTERY_STATUS", "SUMMARY_REPORT"};
        return types[random.nextInt(types.length)];
    }
    
    private String getRandomStatus() {
        String[] statuses = {"PENDING", "GENERATING", "COMPLETED", "FAILED"};
        return statuses[random.nextInt(statuses.length)];
    }
    
    private String getRandomFormat() {
        String[] formats = {"PDF", "EXCEL", "JSON"};
        return formats[random.nextInt(formats.length)];
    }
    
    private String generateRandomFilePath() {
        String[] formats = {"pdf", "xlsx", "json"};
        String format = formats[random.nextInt(formats.length)];
        return "/reports/" + ThreadLocalRandom.current().nextInt(1000, 9999) + "_report." + format;
    }
}
