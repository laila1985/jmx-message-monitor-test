
package com.example.jmx.example2;

import javax.management.MBeanServer;
import javax.management.ObjectName;
import java.lang.management.ManagementFactory;

public class JmxMonitoringApplication {

    public static void main(String[] args) throws Exception {

        // 1. Create JVM monitor
        JvmMonitor jvmMonitor = new JvmMonitor();

        // 2. Get platform MBeanServer
        MBeanServer server =
                ManagementFactory.getPlatformMBeanServer();

        // 3. Define MBean name
        ObjectName jvmObjectName = new ObjectName(
                "com.example.jmx:type=JvmMonitor"
        );

        // 4. Register MBean
        server.registerMBean(jvmMonitor, jvmObjectName);

        System.out.println("JVM Monitor registered successfully!");

        // Keep application running for JConsole
        Thread.currentThread().join();
    }
}
