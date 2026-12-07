
package com.example.jmx.example2;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.lang.management.ThreadMXBean;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.OperatingSystemMXBean;

public class JvmMonitor implements JvmMonitorMBean {

    private final MemoryMXBean memoryBean;
    private final ThreadMXBean threadBean;
    private final OperatingSystemMXBean osBean;

    public JvmMonitor() {
        memoryBean = ManagementFactory.getMemoryMXBean();
        threadBean = ManagementFactory.getThreadMXBean();
        osBean = ManagementFactory.getOperatingSystemMXBean();
    }

    public void printMemoryUsage() {

        MemoryUsage heap = memoryBean.getHeapMemoryUsage();

        System.out.println("===== JVM MEMORY =====");

        System.out.println(
                "Heap Used: " + toMB(heap.getUsed()) + " MB"
        );

        System.out.println(
                "Heap Max: " + toMB(heap.getMax()) + " MB"
        );

        MemoryUsage nonHeap = memoryBean.getNonHeapMemoryUsage();

        System.out.println(
                "Non-Heap Used: " + toMB(nonHeap.getUsed()) + " MB"
        );
    }

    public void printThreadUsage() {

        System.out.println("===== JVM THREADS =====");

        System.out.println(
                "Active Threads: " + threadBean.getThreadCount()
        );

        System.out.println(
                "Peak Threads: " + threadBean.getPeakThreadCount()
        );

        System.out.println(
                "Total Started Threads: "
                        + threadBean.getTotalStartedThreadCount()
        );
    }

    public void printGarbageCollectorUsage() {

        System.out.println("===== GARBAGE COLLECTOR =====");

        for (GarbageCollectorMXBean gc :
                ManagementFactory.getGarbageCollectorMXBeans()) {

            System.out.println(
                    gc.getName()
                            + " | Collections: "
                            + gc.getCollectionCount()
                            + " | Time: "
                            + gc.getCollectionTime() + " ms"
            );
        }
    }

    public void printCpuUsage() {

        System.out.println("===== CPU =====");

        if (osBean instanceof
                com.sun.management.OperatingSystemMXBean extendedBean) {

            System.out.println(
                    "Process CPU Load: "
                            + extendedBean.getProcessCpuLoad()
            );

            System.out.println(
                    "System CPU Load: "
                            + extendedBean.getCpuLoad()
            );
        }
    }

    private long toMB(long bytes) {
        return bytes / (1024 * 1024);
    }

    @Override
    public long getHeapUsedMB() {
        return toMB(memoryBean.getHeapMemoryUsage().getUsed());
    }

    @Override
    public long getHeapMaxMB() {
        return toMB(memoryBean.getHeapMemoryUsage().getMax());
    }

    @Override
    public int getActiveThreads() {
        return threadBean.getThreadCount();
    }

    @Override
    public int getPeakThreads() {
        return threadBean.getPeakThreadCount();
    }

    @Override
    public long getTotalStartedThreads() {
        return threadBean.getTotalStartedThreadCount();
    }
}
