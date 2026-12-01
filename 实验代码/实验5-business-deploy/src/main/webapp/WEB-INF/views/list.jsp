<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>学生成绩管理</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial, sans-serif; margin: 32px; color: #222; }
        h1 { font-size: 22px; margin: 0 0 16px; }
        table { border-collapse: collapse; width: 100%; font-size: 14px; }
        th, td { border: 1px solid #d9d9d9; padding: 8px 10px; text-align: left; }
        th { background: #edf2f9; font-weight: 600; }
        tr:nth-child(even) td { background: #fafcff; }
        .fail { color: #c0392b; font-weight: 600; }
        .pass { color: #1e8449; }
        .empty { color: #888; padding: 20px 0; }
        .box { border: 1px solid #d9d9d9; border-radius: 6px; padding: 16px 20px; margin-top: 22px; max-width: 520px; }
        .box h2 { font-size: 16px; margin: 0 0 12px; }
        label { display: inline-block; width: 62px; color: #555; }
        input[type=text], input[type=password], input[type=number] { padding: 5px 8px; width: 200px; border: 1px solid #ccc; border-radius: 4px; }
        button { padding: 6px 16px; background: #2d6cdf; color: #fff; border: 0; border-radius: 4px; cursor: pointer; }
        .msg { color: #c0392b; margin-bottom: 12px; }
        .bar { margin-bottom: 14px; font-size: 14px; color: #555; }
        .bar a { color: #2d6cdf; text-decoration: none; margin-left: 12px; }
    </style>
</head>
<body>
<h1>学生成绩管理</h1>
<p class="bar">
    当前用户：${sessionScope.loginUser.realName}
    <a href="${pageContext.request.contextPath}/score/stats">统计</a>
    <a href="${pageContext.request.contextPath}/logout">退出</a>
</p>

<form class="bar" method="get" action="${pageContext.request.contextPath}/score/list">
    课程筛选：<input type="text" name="course" value="${course}" placeholder="留空为全部">
    <button type="submit">查询</button>
</form>

<c:if test="${empty scores}">
    <p class="empty">暂无成绩数据</p>
</c:if>

<c:if test="${not empty scores}">
<table>
    <tr><th>序号</th><th>学号</th><th>课程</th><th>成绩</th><th>是否及格</th>
        <th>修改人</th><th>修改时间</th><th>修改成绩</th></tr>
    <c:forEach var="s" items="${scores}">
        <tr>
            <td>${s.id}</td>
            <td>${s.studentNo}</td>
            <td>${s.course}</td>
            <td>${s.score}</td>
            <td>
                <c:choose>
                    <c:when test="${s.score >= 60}"><span class="pass">及格</span></c:when>
                    <c:otherwise><span class="fail">不及格</span></c:otherwise>
                </c:choose>
            </td>
            <td>${s.modifyBy}</td>
            <td>${s.updateTimeText}</td>
            <td>
                <form method="post" action="${pageContext.request.contextPath}/score/update" style="margin:0">
                    <input type="hidden" name="id" value="${s.id}">
                    <input type="number" name="score" step="0.1" min="0" max="100"
                           value="${s.score}" style="width:70px">
                    <button type="submit">保存</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
</c:if>

<div class="box">
    <h2>新增成绩</h2>
    <form method="post" action="${pageContext.request.contextPath}/score/add">
        <p><label>学号</label><input type="text" name="studentNo" value="2024006" required></p>
        <p><label>课程</label><input type="text" name="course" value="Java程序设计" required></p>
        <p><label>成绩</label><input type="number" name="score" step="0.1" min="0" max="100"
                                      value="76.0" required></p>
        <p><button type="submit">提交</button></p>
    </form>
</div>
</body>
</html>
