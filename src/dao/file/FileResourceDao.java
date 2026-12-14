package dao.file;

import common.BusinessException;
import dao.ResourceDao;
import entity.CampusResource;
import enums.ResourceStatus;
import utils.FileUtil;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * 资源数据访问层：只负责 resource.txt 的读写
 *
 * <p>所属层：数据访问层（文件实现）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class FileResourceDao implements ResourceDao {

    /** 饿汉单例：类加载即创建，JVM 保证线程安全 */
    private static final FileResourceDao INSTANCE = new FileResourceDao();

    public static FileResourceDao getInstance() {
        return INSTANCE;
    }

    /** 私有构造：禁止外部 new，创建动作只能走 getInstance() */
    private FileResourceDao() {
    }

    private static final String FILE = "resource.txt";

    public List<CampusResource> loadAll() {
        List<CampusResource> list = new ArrayList<>();
        FileUtil.ensureFile(FILE);
        File file = new File(FILE);
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] a = line.split(",", -1);
                if (a.length < 6) {
                    continue;                       // 字段缺失的脏行跳过，不让程序崩
                }
                list.add(new CampusResource(a[0], a[1], a[2],
                        ResourceStatus.valueOf(a[3]), a[4], a[5]));
            }
        } catch (IOException e) {
            throw new BusinessException("加载资源数据失败", e);
        }
        return list;
    }

    public void saveAll(List<CampusResource> list) {
        FileUtil.ensureFile(FILE);
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(FILE), StandardCharsets.UTF_8))) {
            for (CampusResource r : list) {
                bw.write(r.getId() + "," + r.getName() + "," + r.getType() + ","
                        + r.getStatus().name() + "," + r.getLocation() + ","
                        + (r.getDescription() == null ? "" : r.getDescription()));
                bw.newLine();
            }
            bw.flush();
        } catch (IOException e) {
            throw new BusinessException("保存资源数据失败", e);
        }
    }

}
