package com.example.jmx.example2;


public interface JvmMonitorMBean {

    long getHeapUsedMB();

    long getHeapMaxMB();

    int getActiveThreads();

    int getPeakThreads();

    long getTotalStartedThreads();
}

