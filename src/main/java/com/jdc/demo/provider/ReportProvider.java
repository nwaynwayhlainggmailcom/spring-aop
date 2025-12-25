package com.jdc.demo.provider;

import java.time.Duration;

import org.springframework.stereotype.Component;

import com.jdc.demo.aspect.PerformanceLogger;
import com.jdc.demo.ds.Report;

@Component
public class ReportProvider {
	
	@PerformanceLogger
	public Report provideReport() {
		try {
			Thread.sleep(Duration.ofSeconds(2));
			System.out.println("ReportProvider::provideReport()");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return new Report();
	}

}
