package utils;

import java.io.InputStream;
import java.util.Properties;

/**
 * 配置工具：读 application.properties 的 storageType
 * 容错：文件缺失 / 键缺失 / 值非法 一律降级为 file
 *
 * <p>所属层：工具层（Utils）。</p>
 *
 * @author 软件构造综合实践
 * @version 1.0
 */
public class ConfigUtil {

    private static final Properties PROPS = new Properties();
    private static boolean loaded = false;

    private ConfigUtil() {
    }

    private static synchronized void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        try (InputStream in = ConfigUtil.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (in == null) {
                System.out.println("[提示] 未找到 application.properties，默认文件存储");
                return;
            }
            PROPS.load(in);
        } catch (Exception e) {
            System.out.println("[提示] 配置读取失败，默认文件存储");
        }
    }

    public static String getStorageType() {
        load();
        String type = PROPS.getProperty("storageType", "file").trim().toLowerCase();
        if (!"file".equals(type) && !"db".equals(type)) {
            System.out.println("[提示] storageType 非法，已降级为 file");
            return "file";
        }
        return type;
    }

    public static String get(String key, String defaultValue) {
        load();
        return PROPS.getProperty(key, defaultValue);
    }

}
