package service.decorator;

import common.Result;
import entity.ReserveRecord;
import entity.ResourceStatDTO;
import entity.User;
import service.ReserveQueryService;

import java.util.List;

/**
 * 装饰器1：耗时监控（组合而非继承）
 */
public class TimingDecorator implements ReserveQueryService {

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
            System.out.println("[性能] 统计耗时 " + (System.currentTimeMillis() - begin) + "ms");
        }
    }

    @Override
    public Result<List<ResourceStatDTO>> topN(int n) {
        long begin = System.currentTimeMillis();
        try {
            return target.topN(n);
        } finally {
            System.out.println("[性能] TOP" + n + " 耗时 "
                    + (System.currentTimeMillis() - begin) + "ms");
        }
    }

    @Override
    public Result<List<ReserveRecord>> listAll(User admin) {
        return target.listAll(admin);
    }

}
