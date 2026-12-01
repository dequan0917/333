<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>成绩统计</title>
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
<h1>班级成绩统计</h1>
<p class="bar">
    课程范围：${empty course ? "全部课程" : course}
    <a href="${pageContext.request.contextPath}/score/list">返回列表</a>
</p>

<table style="max-width:520px">
    <tr><th>指标</th><th>数值</th></tr>
    <tr><td>记录数</td><td>${total}</td></tr>
    <tr><td>平均分</td><td>${average}</td></tr>
    <tr><td>及格率（不低于 60 分）</td>
        <td>${passRate}%</td></tr>
</table>

<p class="empty" style="margin-top:18px">
    统计口径：平均分 = 成绩之和 ÷ 记录数；及格率 = 不及格之外的记录数 ÷ 记录数。
</p>
</body>
</html>
