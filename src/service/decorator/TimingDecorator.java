package service.decorator;

import common.Result;
import entity.ReserveRecord;
import entity.ResourceStatDTO;
import entity.User;
import service.ReserveQueryService;

import java.util.List;

/**
 * 装饰器1：耗时监控（组合而非继承）
 *
 * <p>所属层：业务增强层（装饰器）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class TimingDecorator implements ReserveQueryService {

    /** 默认不输出；需要看耗时时加 -Dperf.log=true（任务13 要求 Service 层无打印） */
    private static final boolean PERF_LOG = Boolean.getBoolean("perf.log");

    private final ReserveQueryService target;

    public TimingDecorator(ReserveQueryService target){
        this.target = target;
    }

    @Override
    public Result<List<ResourceStatDTO>> statByResource() {
        long begin = System.currentTimeMillis();
        try {
            return target.statByResource();
        } finally {
            if (PERF_LOG) {
                System.out.println("[性能] 统计耗时 " + (System.currentTimeMillis() - begin) + "ms");
            }
        }
    }

    @Override
    public Result<List<ResourceStatDTO>> topN(int n) {
        long begin = System.currentTimeMillis();
        try {
            return target.topN(n);
        } finally {
            if (PERF_LOG) {
                System.out.println("[性能] TOP" + n + " 耗时 "
                        + (System.currentTimeMillis() - begin) + "ms");
            }
        }
    }

    @Override
    public Result<List<ReserveRecord>> listAll(User admin) {
        return target.listAll(admin);
    }

}
