package utils;

import common.Result;
import common.util.ThreadPoolUtil;
import entity.ReserveRecord;
import entity.User;
import service.ReserveRecordService;

import java.time.LocalDateTime;

/**
 * 任务17：模拟多用户并发预约，验证加锁后数据不错乱
 * 用法：先保证存在一个可预约资源（如 R001），再运行本类的 main
 * 说明：演示/验证类，不属于业务代码
 *
 * <p>所属层：工具层（Utils）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class ConcurrentReserveDemo {

    public static void main(String[] args) throws Exception {
        ReserveRecordService reserveService = ReserveRecordService.getInstance();
        User student = new User("student", "123456", "student", LocalDateTime.now());

        Thread[] threads = new Thread[5];
        for (int i = 0; i < threads.length; i++) {
            final int no = i + 1;
            threads[i] = new Thread(() -> {
                LocalDateTime start = LocalDateTime.now().plusDays(no);
                Result<ReserveRecord> r = reserveService.submit("R001", start,
                        start.plusHours(1), "并发测试-" + no, student);
                System.out.println("线程" + no + " -> " + r.getMsg());
            }, "user-" + no);
        }
        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }

        Result<java.util.List<ReserveRecord>> mine = reserveService.listMine(student);
        System.out.println("并发提交后我的预约条数 = " + mine.getData().size());
        ThreadPoolUtil.shutdown();
    }
}
