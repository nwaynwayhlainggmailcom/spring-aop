package com.jdc.demo.repository;

import java.time.Duration;

import org.springframework.stereotype.Component;

import com.jdc.demo.aspect.PerformanceLogger;
import com.jdc.demo.ds.FormattedReport;

@Component
public class ReportRepository {
	
	@PerformanceLogger
	public void save(FormattedReport report) {
		try {
			Thread.sleep(Duration.ofSeconds(1));
			System.out.println("ReportRepository::save(FormattedReport report)");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
