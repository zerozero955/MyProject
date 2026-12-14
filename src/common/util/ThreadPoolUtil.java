package common.util;

import java.util.concurrent.*;

/**
 * 自定义线程池工具类（任务书要求：不用 Executors，手写参数）
 * 用途：① 异步写日志 ② 异步跑统计
 *
 * <p>所属层：公共工具层。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class ThreadPoolUtil {

    private static final ThreadPoolExecutor POOL = new ThreadPoolExecutor(
            2,                                  // 核心线程数
            4,                                  // 最大线程数
            60L, TimeUnit.SECONDS,              // 空闲存活时间
            new ArrayBlockingQueue<>(100),      // 有界队列，防止任务堆积 OOM
            new NamedDaemonThreadFactory(),     // 守护线程：不让池线程把 JVM 拖住
            new ThreadPoolExecutor.CallerRunsPolicy());   // 队列满时由调用线程执行，不丢任务

    private ThreadPoolUtil(){}

    public static void submit(Runnable task){
        POOL.execute(task);
    }

    public static <T> Future<T> submit(Callable<T> task) {
        return POOL.submit(task);
    }

    /** 线程工厂：具名 + 守护线程（否则主线程结束后 JVM 不会退出，程序"假死"） */
    private static class NamedDaemonThreadFactory implements ThreadFactory {
        private final java.util.concurrent.atomic.AtomicInteger seq =
                new java.util.concurrent.atomic.AtomicInteger(1);

        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(r, "campus-pool-" + seq.getAndIncrement());
            t.setDaemon(true);
            return t;
        }
    }

    /** 关闭线程池，等待已提交任务执行完 */
    public static void shutdown() {
        POOL.shutdown();
        try {
            if (!POOL.awaitTermination(5, TimeUnit.SECONDS)) {
                POOL.shutdownNow();
            }
        } catch (InterruptedException e) {
            POOL.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
