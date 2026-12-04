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