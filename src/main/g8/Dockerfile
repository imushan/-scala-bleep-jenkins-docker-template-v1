FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# 复制分拣后的依赖到 lib/ 目录（合并 lib_deps 和 lib_app）
COPY out/lib_deps/ /app/lib/
COPY out/lib_app/ /app/lib/

# 复制启动脚本
COPY out/bin/ /app/bin/

# 确保启动脚本可执行
RUN chmod +x /app/bin/*

# 添加 PATH 环境变量
ENV PATH="/app/bin:\${PATH}"

# 直接使用启动脚本
ENTRYPOINT ["/app/bin/$name;format="normalize"$"]
