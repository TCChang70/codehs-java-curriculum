<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
         isErrorPage="true" %>
<!DOCTYPE html>
<html lang="zh-TW">
<head>
  <meta charset="UTF-8">
  <title>伺服器錯誤 (500)</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container error-page">
  <h1>500 — 伺服器錯誤</h1>
  <p>伺服器發生內部錯誤，請稍後再試。</p>
  <a href="${pageContext.request.contextPath}/todos" class="btn btn-primary">返回清單</a>
</div>
</body>
</html>
