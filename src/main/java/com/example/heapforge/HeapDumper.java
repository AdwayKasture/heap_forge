package com.example.heapforge;

import javax.management.MBeanServer;
import java.io.File;
import java.lang.management.ManagementFactory;
import java.nio.file.Path;

import com.sun.management.HotSpotDiagnosticMXBean;

public class HeapDumper {

    public static Path dump(Path outputPath, boolean live) throws Exception {
        File file = outputPath.toFile();
        if (file.exists()) {
            if (!file.delete()) {
                throw new RuntimeException("Could not delete existing dump file: " + outputPath);
            }
        }

        MBeanServer server = ManagementFactory.getPlatformMBeanServer();
        HotSpotDiagnosticMXBean bean = ManagementFactory.newPlatformMXBeanProxy(
            server,
            "com.sun.management:type=HotSpotDiagnostic",
            HotSpotDiagnosticMXBean.class
        );

        bean.dumpHeap(outputPath.toString(), live);
        return outputPath;
    }
}
