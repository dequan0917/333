# 固定 Tomcat 9（javax.*），避免 latest 升级到 Tomcat 10 导致 Servlet 不可用
FROM tomcat:9.0-jdk8-temurin
ENV TZ=Asia/Shanghai
RUN rm -rf /usr/local/tomcat/webapps/ROOT
COPY target/score-management.war /usr/local/tomcat/webapps/
EXPOSE 8080
