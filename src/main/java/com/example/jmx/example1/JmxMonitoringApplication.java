package com.example.jmx.example1;

import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class JmxMonitoringApplication {

    public static void main(String[] args) throws Exception {

        // 1. Create our monitoring bean
        MessageMonitor monitor = new MessageMonitor();

        // 2. Get the JVM platform MBeanServer
        MBeanServer server =
                ManagementFactory.getPlatformMBeanServer();

        // 3. Define the MBean name
        ObjectName objectName = new ObjectName(
                "com.example.jmx:type=MessageMonitor"
        );

        // 4. Register our MBean
        server.registerMBean(monitor, objectName);

        System.out.println("JMX MBean registered successfully");

        // 5. Create the message processor
        MessageProcessor processor =
                new MessageProcessor(monitor);

        // 6. Schedule message processing
        ScheduledExecutorService executor =
                Executors.newSingleThreadScheduledExecutor();

        executor.scheduleAtFixedRate(
                processor::processNextMessage,
                0,
                2,
                TimeUnit.SECONDS
        );

        Runtime.getRuntime().addShutdownHook(
                new Thread(executor::shutdown)
        );

        System.out.println("Application started...");
        System.out.println("Open JConsole to monitor the application.");
    }
}

