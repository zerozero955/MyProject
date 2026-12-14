# 校园资源预约系统

## 一、环境
- JDK 8 及以上（本项目只用 Java 8 语法）
- 纯原生 Java，无第三方框架

## 二、启动
1. 编译：javac -encoding UTF-8 -d out $(find src -name "*.java")
2. 控制台版：java -cp out SystemMain
3. 图形版：java -cp out view.swing.SwingApp

## 三、测试账号
| 角色 | 账号 | 密码 |
|---|---|---|
| 管理员 | admin | 123456 |
| 学生 | student | 123456 |

## 四、数据文件（项目根目录，首次运行自动创建）
user.txt / resource.txt / reserve.txt / operation_log.txt

## 五、切换存储
修改 application.properties：
- storageType=file —— 默认，文件持久化
- storageType=db   —— 需先执行 sql/schema.sql，并填好 db.url / db.user / db.password
  改完重启即可，业务代码一行不用动。

## 六、目录
src/
├─ entity/  enums/  common/  common/annotation/  exception/
├─ dao/  dao/file/  dao/db/
├─ service/  service/decorator/
├─ controller/
├─ view/  view/printer/  view/swing/
└─ utils/

## 七、代码规范
- 包结构：`entity / enums / common(annotation,util) / exception / dao(file,db) / service(decorator) / controller / view(printer,swing) / utils`，依赖方向固定为 view → controller → service → dao。
- 命名：类名大驼峰、方法名小驼峰动词开头、常量全大写；接口以能力命名（`ReserveQueryService`、`ReserveReferenceQuery`），实现类以层为前缀（`FileUserDao`、`DBUserDao`）。
- 注释：每个类头部有 Javadoc，写明「职责 / 所属层 / @author / @version」；关键业务分支有行内注释；业务异常只输出中文提示，不打印堆栈。
- 资源管理：所有文件流用 try-with-resources；内存集合在 Service 层加锁；线程池线程为守护线程，退出时由关闭钩子排空任务。
