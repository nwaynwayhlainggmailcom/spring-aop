package com.jdc.demo.formatter;

import java.time.Duration;

import org.springframework.stereotype.Component;

import com.jdc.demo.aspect.PerformanceLogger;
import com.jdc.demo.ds.FormattedReport;
import com.jdc.demo.ds.Report;

@Component
public class ReportFormatter {
	
	@PerformanceLogger
	public FormattedReport formattedReport(Report report) {
		
		try {
			Thread.sleep(Duration.ofSeconds(3));
			System.out.println("ReportFormatter::formattedReport()");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new FormattedReport();
	}

}
