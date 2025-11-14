package tl;

import java.util.UUID;

import static org.testng.internal.Utils.log;

class LogTraceContext {

    private static final ThreadLocal<String> traceIdThreadLocal = new ThreadLocal<>();

    public static void setTraceId(String traceId) {
        traceIdThreadLocal.set(traceId);
    }

    public static String getTraceId() {
        return traceIdThreadLocal.get();
    }

    public static void clear() {
        traceIdThreadLocal.remove();
    }
}

public class TraceIdExample {

    public static void main(String[] args) {
        Runnable requestTask = () -> {
            String traceId = UUID.randomUUID().toString();
            LogTraceContext.setTraceId(traceId);
            try {
                log("Start processing");
                Thread.sleep((long) (Math.random() * 1000));
                log("Finished processing");
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                LogTraceContext.clear();
            }
        };

        for (int i = 0; i < 3; i++) {
            new Thread(requestTask, "Requeset-" + i).start();
        }
    }

    private static void log(String message) {
        String traceId = LogTraceContext.getTraceId();
        String threadName = Thread.currentThread().getName();
        System.out.println("[" + threadName + "] traceId = " + traceId + "-" + message);
    }
}
