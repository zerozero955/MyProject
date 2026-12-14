import common.util.ThreadPoolUtil;
import service.ReserveRecordService;
import service.ResourceService;
import service.UserService;
import view.MainView;

/**
 * 程序入口：只负责启动，不写任何业务
 * 调用链：SystemMain -> MainView -> Controller -> Service -> Dao
 *
 * <p>所属层：启动层（Application）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */

public class SystemMain {
    public static void main(String[] args) {
        // 退出时关闭线程池，等待异步日志写完，避免日志丢失（任务17 / 18 要求）
        Runtime.getRuntime().addShutdownHook(new Thread(ThreadPoolUtil::shutdown, "pool-shutdown"));

        // 三个 Service 都是饿汉单例：这里只"取"，同时触发数据加载
        UserService userService = UserService.getInstance();
        ResourceService resourceService = ResourceService.getInstance();
        ReserveRecordService reserveService = ReserveRecordService.getInstance();

        // 装配跨模块查询：资源删除前要问预约模块"这个资源有没有已通过的预约"
        resourceService.setReferenceQuery(reserveService);

        // 入口只启动视图，业务全部由 view -> controller -> service 完成
        new MainView().start();

    }

}
