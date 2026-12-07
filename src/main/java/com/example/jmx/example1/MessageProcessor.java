package com.example.jmx.example1;


import java.util.concurrent.ThreadLocalRandom;

public class MessageProcessor {

    private final MessageMonitor monitor;

    public MessageProcessor(MessageMonitor monitor) {
        this.monitor = monitor;
    }

    public void processNextMessage() {

        if (!monitor.isProcessingEnabled()) {
            return;
        }

        try {
            long messageId = System.nanoTime();

            System.out.println(
                    "Processing message: " + messageId
            );

            // Simulate a processing failure (20%)
            if (ThreadLocalRandom.current().nextInt(100) < 20) {
                throw new RuntimeException(
                        "Simulated message processing failure"
                );
            }

            monitor.recordSuccess();

            System.out.println("Message processed successfully");

        } catch (Exception exception) {

            monitor.recordFailure(exception.getMessage());

            System.err.println(
                    "Message processing failed: "
                            + exception.getMessage()
            );
        }
    }
}
