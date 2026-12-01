package com.javaee.hello;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Logger;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(HelloServlet.class.getName());

    @Override
    public void init() {
        LOG.info("[Lifecycle] init() 被调用，Servlet 实例创建");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "同学";
        }

        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html><head><meta charset=\"UTF-8\"><title>Hello Servlet</title></head>");
        out.println("<body style=\"font-family:Microsoft YaHei;padding:40px\">");
        out.println("<h1>Hello, " + name + "!</h1>");
        out.println("<p>服务器时间：" + time + "</p>");
        out.println("<p>运行于 Tomcat 9 / JavaEE8（javax.servlet.*）</p>");
        out.println("<p><a href=\"hello?name=%E6%9D%8E%E5%BA%94%E5%B9%B3\">带参数再访问一次</a></p>");
        out.println("</body></html>");
    }

    @Override
    public void destroy() {
        LOG.info("[Lifecycle] destroy() 被调用，Servlet 销毁");
    }
}
