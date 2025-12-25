package com.jdc.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jdc.demo.ds.FormattedReport;
import com.jdc.demo.ds.Report;
import com.jdc.demo.formatter.ReportFormatter;
import com.jdc.demo.logger.PerformanceLogger;
import com.jdc.demo.provider.ReportProvider;
import com.jdc.demo.repository.ReportRepository;
import static com.jdc.demo.logger.PerformanceLogger.PerformanceLoggerInfo;

@Service
public class ReportService {
	
	@Autowired
	private ReportProvider reportProvider;
	@Autowired
	private ReportFormatter reportFormatter;
	@Autowired
	private ReportRepository reportRepository;
	
	
	public void doAction() {
//		PerformanceLogger logger = new PerformanceLogger();
//		PerformanceLoggerInfo info = logger.startTime("reportProvider.providerReport()");
//		Report report = reportProvider.provideReport();
//		logger.endTime(info);
//		
//		info = logger.startTime("reportFormatter.formattedReport(report)");
//		FormattedReport formattedReport = reportFormatter.formattedReport(report);
//		logger.endTime(info);
//		
//		
//		info = logger.startTime("reportRepository.save(formattedReport(report))");
//		FormattedReport 
		
		Report report = reportProvider.provideReport();
		FormattedReport formattedReport = reportFormatter.formattedReport(report);
		reportRepository.save(formattedReport);
		
	}
	

}
