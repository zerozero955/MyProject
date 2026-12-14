package utils;

import common.BusinessException;
import entity.User;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * 文件持久化工具类：自动创建、读取、写回
 * 设计原则：迪米特法则——业务代码不直接接触 IO 流，只调用本类
 * 约束：私有构造，禁止实例化；所有方法 public static
 *
 * <p>所属层：工具层（Utils）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class FileUtil {

    /** 文件不存在则自动创建（含父目录） */
    public static void ensureFile(String path) {
        File file = new File(path);
        try {
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            throw new RuntimeException("创建数据文件失败：" + path, e);
        }
    }

    /** 按行写文件：供报表导出复用 */
    public static void writeLines(String path, List<String> lines) {
        ensureFile(path);
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(path), StandardCharsets.UTF_8))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
            bw.flush();
        } catch (IOException e) {
            throw new BusinessException("导出文件失败：" + path, e);
        }
    }

}
