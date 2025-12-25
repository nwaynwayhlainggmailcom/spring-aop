package com.jdc.demo.logger;

public class PerformanceLogger {
	
	public PerformanceLoggerInfo startTime(String name) {
		return new PerformanceLoggerInfo(name, System.currentTimeMillis());
	}
	public void endTime(PerformanceLoggerInfo info) {
		long startTime = info.getStartTime();
		long currentTime = System.currentTimeMillis();
		System.out.println("%s method take times %s milliseconds".formatted(info.getName(),(currentTime-startTime)));
	}
	
	public static class PerformanceLoggerInfo {
		private String name;
		private long startTime;
		public PerformanceLoggerInfo(String name, long startTime) {
			super();
			this.name = name;
			this.startTime = startTime;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public long getStartTime() {
			return startTime;
		}
		
		
		
	}
	
	
	

}
