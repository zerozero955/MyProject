package view.printer;

import entity.ResourceStatDTO;
import utils.FileUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 适配器：把 FileUtil.writeLines（写字符串行）适配成 ReportPrinter（打印 DTO 列表）
 * 被适配者：FileUtil；目标接口：ReportPrinter
 *
 * <p>所属层：视图层（报表输出）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class TxtReportAdapter implements ReportPrinter {

    private final String filePath;

    public TxtReportAdapter(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void print(List<ResourceStatDTO> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("（报表为空，未导出）");
            return;
        }
        List<String> lines = new ArrayList<>();
        lines.add("资源ID,名称,总申请,通过,驳回,取消,通过率");
        for (ResourceStatDTO d : list) {
            lines.add(d.getResourceId() + "," + d.getResourceName() + ","
                    + d.getTotalApplyCount() + "," + d.getPassCount() + ","
                    + d.getRejectCount() + "," + d.getCancelCount() + ","
                    + String.format("%.1f%%", d.getPassRate() * 100));
        }
        FileUtil.writeLines(filePath, lines);
        System.out.println("已导出：" + filePath);
    }
}
