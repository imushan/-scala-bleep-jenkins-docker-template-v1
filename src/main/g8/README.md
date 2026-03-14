# Scala Bleep Jenkins Docker Giter8 Template

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

Giter8 模板用于快速创建基于 Bleep 构建工具的 Scala 项目，集成 Jenkins CI/CD 和 Docker 部署。

## 特性

- **Bleep 0.0.14**: 轻量级高效的 Scala 构建工具
- **Scala 3.3.0**: 支持最新的 Scala 3 特性
- **Jenkins Pipeline**: 完整的 CI/CD 流水线，支持 Docker 构建和 ACR 推送
- **Docker 优化**: JAR 包分拣，优化 Docker 多层缓存
- **微信通知**: 构建结果自动推送微信机器人
- **VSCode 配置**: 包含 Metals 调试配置
- **零 SBT 依赖**: 使用 Coursier 运行模板，不需要安装 SBT

## 前置条件

- **Java 17+**
- **Coursier** (用于运行 giter8 模板)

安装 Coursier:
```bash
# Linux/macOS
curl -fL https://github.com/coursier/launchers/raw/master/cs-x86_64-pc-linux.gz | gzip -d > cs
chmod +x cs
sudo mv cs /usr/local/bin/cs
cs setup

# 验证安装
cs --version
```

## 使用方法

### 方式一：本地测试模板

```bash
cs launch org.foundweekends.giter8 -- --name=myproject file:///opt/g8/scala-bleep-jenkins-docker.g8
```

### 方式二：发布到 Gitee 后使用

```bash
# 发布模板到 Gitee
cd /opt/g8/scala-bleep-jenkins-docker.g8
git init
git add .
git commit -m "Initial commit"
git remote add origin git@gitee.com:your-user/scala-bleep-jenkins-docker.g8.git
git push -u origin master

# 用户使用模板
cs launch org.foundweekends.giter8 -- your-user/scala-bleep-jenkins-docker.g8
```

### 方式三：使用完整参数

```bash
cs launch org.foundweekends.giter8 -- \
  --name=myproject \
  --organization=com.mycompany \
  --mainClass=com.mycompany.MainApp \
  --scala_version=3.3.0 \
  --acr_registry=crpi-xxx.cn-shanghai.cr.aliyuncs.com \
  --acr_namespace=my-namespace \
  --git_repo=https://gitee.com/user/repo.git \
  file:///opt/g8/scala-bleep-jenkins-docker.g8
```

## 模板参数

| 参数 | 描述 | 默认值 |
|------|------|--------|
| `name` | 项目名称 | `myapp` |
| `description` | 项目描述 | `A Scala application with Bleep build tool` |
| `organization` | 组织/包名 | `com.app` |
| `package` | Scala 包名 | `$organization$` |
| `mainClass` | 主类全限定名 | `$organization$.MainApp` |
| `scala_version` | Scala 版本 | `3.3.0` |
| `acr_registry` | 阿里云镜像仓库地址 | `your-registry.cn-shanghai.cr.aliyuncs.com` |
| `acr_namespace` | ACR 命名空间 | `your-namespace` |
| `git_repo` | Git 仓库地址 | `https://gitee.com/your-user/your-repo.git` |
| `git_credentials_id` | Jenkins Git 凭据 ID | `gitee-token` |
| `wechat_robot_id` | 微信机器人 ID | `wechat-jenkins-01` |
| `wechat_at` | 微信通知提醒用户 | `18201930576` |

## 生成后操作

```bash
# 进入项目目录
cd myproject

# 编译项目
bleep compile myproject

# 运行测试
bleep test tests

# 运行应用
bleep run myproject

# 构建分发（用于 Docker 构建）
./bleep my-dist

# 构建 Docker 镜像
docker build -t myproject .
```

## 项目结构

```
myproject/
├── bleep.yaml              # Bleep 构建配置
├── .scalafmt.conf          # 代码格式化配置
├── .gitignore
├── Dockerfile              # Docker 镜像定义
├── Jenkinsfile             # CI/CD 流水线
├── README.md               # 项目说明
├── myproject/              # 主应用模块
│   └── src/scala/com/app/
│       └── MainApp.scala   # 简单 IOApp 示例
├── tests/                  # 测试模块
│   └── src/scala/com/app/
│       └── MainAppTest.scala
├── scripts/                # 构建脚本模块（必须保留）
│   └── src/scala/bleep/scripts/
│       └── CustomDist.scala
└── .vscode/
    └── launch.json         # VSCode 调试配置
```

## Jenkins 配置

### 必需凭据

1. **acr-credentials**: 阿里云镜像仓库用户名/密码
2. **gitee-token**: Git 仓库访问令牌

### 环境变量（可选）

- `WECHAT_ROBOT_ID`: 微信机器人 ID
- `WECHAT_AT`: 通知提醒的用户手机号

## 常用命令

| 命令 | 说明 |
|------|------|
| `bleep compile <project>` | 编译项目 |
| `bleep test tests` | 运行所有测试 |
| `bleep run <project>` | 运行应用 |
| `bleep fmt` | 格式化代码 |
| `./bleep my-dist` | 构建分发 |

## 重要提示

**scripts 模块必须保留！**

创建新项目时必须保留以下配置：
1. `scripts` 项目模块（用于自定义构建脚本）
2. `scripts` 部分的 `my-dist` 配置（用于 Docker 构建）
3. `scripts/src/scala/bleep/scripts/CustomDist.scala` 脚本文件

删除上述配置将导致 `bleep my-dist` 命令无法执行，进而影响 Jenkins 构建流程。

## 参考文档

- [Giter8 官方文档](https://www.foundweekends.org/giter8/)
- [Coursier 文档](https://get-coursier.io/)
- [Bleep 官方文档](https://bleep.build/)
- [Scala 3 文档](https://docs.scala-lang.org/scala3/)
- [Jenkins Pipeline](https://www.jenkins.io/doc/book/pipeline/)
- [Docker 最佳实践](https://docs.docker.com/develop/develop-images/dockerfile_best-practices/)

## License

MIT
