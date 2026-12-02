package view.printer;

import entity.ResourceStatDTO;

import java.util.List;

/**
 * 报表输出接口：适配器模式里的"目标接口"
 */
public interface ReportPrinter {
    void print(List<ResourceStatDTO> list);
}
