package view.printer;

import entity.ResourceStatDTO;

import java.util.List;

/**
 * 报表输出接口：适配器模式里的"目标接口"
 *
 * <p>所属层：视图层（报表输出）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public interface ReportPrinter {
    void print(List<ResourceStatDTO> list);
}
