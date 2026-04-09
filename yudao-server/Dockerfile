## 基础镜像使用JDK17
## FROM openjdk:17-jdk-slim          ## 拉取失败
## FROM eclipse-temurin:17-jre-slim  ## 拉取失败
## FROM eclipse-temurin:21-jre       ## 成功
FROM eclipse-temurin:17-jre

## 创建目录，并使用它作为工作目录
## RUN mkdir -p /app
## WORKDIR /app

RUN mkdir -p /app
WORKDIR /app
## 将后端项目的 Jar 文件，复制到镜像中
COPY ./target/xinghan-server.jar app.jar

## 设置 TZ 时区
ENV TZ=Asia/Shanghai
## 设置 JAVA_OPTS 环境变量，可通过 docker run -e "JAVA_OPTS=" 进行覆盖
ENV JAVA_OPTS="-Xms1024M -Xmx2048M -Djava.security.egd=file:/dev/./urandom -Dfile.encoding=UTF-8 -Duser.timezone=Asia/Shanghai"

## 应用参数
ENV ARGS="--spring.profiles.active=dev --server.port=48081"

## 暴露后端项目的 48081 端口
EXPOSE 48081

## 启动后端项目
CMD java ${JAVA_OPTS} -jar app.jar $ARGS
