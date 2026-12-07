package com.example.jmx.example1;


public interface MessageMonitorMBean {

    long getProcessedMessages();

    long getFailedMessages();

    String getLastFailure();

    boolean isProcessingEnabled();

    void setProcessingEnabled(boolean enabled);

    void resetCounters();
}
