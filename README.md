# My Mod (Fabric 1.21.1)

Minecraft Java **1.21.1** Fabric 模组的空白模板。

## 环境

- JDK 21
- Gradle Wrapper 9.9.4（随仓库提交，不需要单独安装 Gradle）
- Minecraft 1.21.1
- Fabric Loader 0.20.1
- Fabric API 0.116.19+1.21.1
- Yarn 1.21.1+build.3

## 快速开始

```bash
# 用 JDK 21 构建（JAVA_HOME 换成你自己的 JDK 21 路径）
JAVA_HOME=/path/to/jdk-21 ./gradlew build

# 启动带模组的客户端
JAVA_HOME=/path/to/jdk-21 ./gradlew runClient

# 启动带模组的服务端
JAVA_HOME=/path/to/jdk-21 ./gradlew runServer
```

构建产物在 `build/libs/`（模组 jar 与 sources jar）。

第一次构建会下载 Minecraft、映射和依赖，耗时较长。

## 目录结构

```
src/main/java/com/example/mymod/MyMod.java         通用入口（客户端+服务端）
src/client/java/com/example/mymod/client/MyModClient.java  仅客户端入口
src/main/resources/fabric.mod.json                 模组元数据
src/main/resources/assets/mymod/lang/en_us.json    语言文件
gradle.properties                                  版本配置
```

## 改成你自己的模组

全局替换以下标识（IDE 的“在文件中替换”最方便）：

| 当前值 | 含义 |
| --- | --- |
| `mymod` | 模组 ID、mixin 配置、资源目录名 |
| `com.example.mymod` | Java 包名 |
| `MyMod` / `MyModClient` | 入口类名 |
| `My Mod` | 显示名称 |
| `mymod`（`archives_base_name`、`rootProject.name`） | 构建产物名 |

改名后记得同步 `src/` 下的目录名与 `fabric.mod.json` 中的 `id`、入口类路径。

## 许可证

当前为 CC0-1.0（沿用 Fabric 官方模板）。发布前请按你的需要更换 `LICENSE` 和 `fabric.mod.json` 里的 `license`。

## 自动编译

`push` 到 GitHub 后，Actions 会自动用 JDK 21 执行 `./gradlew build`，并在 Actions 的 Artifacts 里提供 `mymod-1.0.0.jar`。工作流文件在 `.github/workflows/build.yml`。

## 推送 GitHub

仓库地址：<https://github.com/MC-blone/mc>（当前为私有仓库，可在 Settings 里改为公开）。

推送到 GitHub 前：

1. 在 GitHub 新建空仓库（远程仓库已创建则跳过），不要勾选自动生成 README。
2. 添加远端并推送：

```bash
git remote add origin <你的仓库地址>
git push -u origin main
```

认证建议使用 GitHub 的凭据管理器、SSH key 或临时 token，**不要**把 token 写进文件、提交信息或 `.git/config` 的 URL 里。若密钥曾经出现在任何 git 历史中，请立即到 GitHub 撤销并重新生成——历史记录删除后仍可能被他人克隆。
