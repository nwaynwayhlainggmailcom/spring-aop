package com.jdc.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.jdc.demo.service.ReportService;

public class Main {

	public static void main(String[] args) {

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		context.registerShutdownHook();
		
		ReportService reportService = context.getBean(ReportService.class);
		reportService.doAction();

	}

}
