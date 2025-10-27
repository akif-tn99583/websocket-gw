package com.technonext.centralizedwebsocketserver.monitoring;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.ThreadMXBean;
import java.lang.management.OperatingSystemMXBean;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MetricsService {

    private final WebSocketSessionTracker sessionTracker;

    public Map<String, Object> getAllMetrics() {
        Map<String, Object> metrics = new HashMap<>();

        metrics.put("websocket", getWebSocketMetrics());
        metrics.put("jvm", getJvmMetrics());
        metrics.put("system", getSystemMetrics());
        metrics.put("timestamp", System.currentTimeMillis());

        return metrics;
    }

    public Map<String, Object> getWebSocketMetrics() {
        Map<String, Object> wsMetrics = new HashMap<>();

        wsMetrics.put("activeConnections", sessionTracker.getActiveConnections());
        wsMetrics.put("activeSessions", sessionTracker.getActiveSessions());
        wsMetrics.put("activeSubscriptions", sessionTracker.getActiveSubscriptions());
        wsMetrics.put("totalConnections", sessionTracker.getTotalConnections());
        wsMetrics.put("totalDisconnections", sessionTracker.getTotalDisconnections());
        wsMetrics.put("subscriptionsByDestination", sessionTracker.getSubscriptionsByDestination());

        return wsMetrics;
    }

    public Map<String, Object> getJvmMetrics() {
        Map<String, Object> jvmMetrics = new HashMap<>();

        // Memory metrics
        MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();
        jvmMetrics.put("heapMemoryUsed", formatBytes(memoryMXBean.getHeapMemoryUsage().getUsed()));
        jvmMetrics.put("heapMemoryMax", formatBytes(memoryMXBean.getHeapMemoryUsage().getMax()));
        jvmMetrics.put("heapMemoryUsedBytes", memoryMXBean.getHeapMemoryUsage().getUsed());
        jvmMetrics.put("heapMemoryMaxBytes", memoryMXBean.getHeapMemoryUsage().getMax());
        jvmMetrics.put("heapMemoryUsedPercent",
                calculatePercentage(memoryMXBean.getHeapMemoryUsage().getUsed(),
                        memoryMXBean.getHeapMemoryUsage().getMax()));

        jvmMetrics.put("nonHeapMemoryUsed", formatBytes(memoryMXBean.getNonHeapMemoryUsage().getUsed()));
        jvmMetrics.put("nonHeapMemoryMax", formatBytes(memoryMXBean.getNonHeapMemoryUsage().getMax()));

        // Thread metrics
        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        jvmMetrics.put("threadCount", threadMXBean.getThreadCount());
        jvmMetrics.put("peakThreadCount", threadMXBean.getPeakThreadCount());
        jvmMetrics.put("daemonThreadCount", threadMXBean.getDaemonThreadCount());

        // Runtime metrics
        Runtime runtime = Runtime.getRuntime();
        jvmMetrics.put("availableProcessors", runtime.availableProcessors());
        jvmMetrics.put("totalMemory", formatBytes(runtime.totalMemory()));
        jvmMetrics.put("freeMemory", formatBytes(runtime.freeMemory()));
        jvmMetrics.put("maxMemory", formatBytes(runtime.maxMemory()));

        return jvmMetrics;
    }

    public Map<String, Object> getSystemMetrics() {
        Map<String, Object> systemMetrics = new HashMap<>();

        OperatingSystemMXBean osMXBean = ManagementFactory.getOperatingSystemMXBean();

        systemMetrics.put("osName", osMXBean.getName());
        systemMetrics.put("osVersion", osMXBean.getVersion());
        systemMetrics.put("osArch", osMXBean.getArch());
        systemMetrics.put("availableProcessors", osMXBean.getAvailableProcessors());
        systemMetrics.put("systemLoadAverage", osMXBean.getSystemLoadAverage());

        // Try to get more detailed OS metrics if available
        if (osMXBean instanceof com.sun.management.OperatingSystemMXBean) {
            com.sun.management.OperatingSystemMXBean sunOsMXBean =
                    (com.sun.management.OperatingSystemMXBean) osMXBean;

            systemMetrics.put("processCpuLoad",
                    String.format("%.2f%%", sunOsMXBean.getProcessCpuLoad() * 100));
            systemMetrics.put("systemCpuLoad",
                    String.format("%.2f%%", sunOsMXBean.getSystemCpuLoad() * 100));
            systemMetrics.put("totalPhysicalMemory",
                    formatBytes(sunOsMXBean.getTotalPhysicalMemorySize()));
            systemMetrics.put("freePhysicalMemory",
                    formatBytes(sunOsMXBean.getFreePhysicalMemorySize()));
            systemMetrics.put("committedVirtualMemory",
                    formatBytes(sunOsMXBean.getCommittedVirtualMemorySize()));
        }

        return systemMetrics;
    }

    private String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        String pre = "KMGTPE".charAt(exp - 1) + "";
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), pre);
    }

    private double calculatePercentage(long used, long max) {
        if (max == 0) return 0;
        return (double) used / max * 100;
    }
}