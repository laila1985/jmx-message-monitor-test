package com.example.jmx.example1;

import java.util.concurrent.atomic.AtomicLong;

public class MessageMonitor implements MessageMonitorMBean {

    private final AtomicLong processedMessages =
            new AtomicLong(0);

    private final AtomicLong failedMessages =
            new AtomicLong(0);

    private volatile String lastFailure = "None";

    private volatile boolean processingEnabled = true;

    @Override
    public long getProcessedMessages() {
        return processedMessages.get();
    }

    @Override
    public long getFailedMessages() {
        return failedMessages.get();
    }

    @Override
    public String getLastFailure() {
        return lastFailure;
    }

    @Override
    public boolean isProcessingEnabled() {
        return processingEnabled;
    }

    @Override
    public void setProcessingEnabled(boolean enabled) {
        this.processingEnabled = enabled;
    }

    @Override
    public void resetCounters() {
        processedMessages.set(0);
        failedMessages.set(0);
        lastFailure = "None";
    }

    public void recordSuccess() {
        processedMessages.incrementAndGet();
    }

    public void recordFailure(String error) {
        failedMessages.incrementAndGet();
        lastFailure = error;
    }
}

