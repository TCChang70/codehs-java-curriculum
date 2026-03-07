<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
         isErrorPage="true" %>
<!DOCTYPE html>
<html lang="zh-TW">
<head>
  <meta charset="UTF-8">
  <title>找不到頁面 (404)</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container error-page">
  <h1>404 — 找不到頁面</h1>
  <p>您所查詢的資源不存在。</p>
  <a href="${pageContext.request.contextPath}/todos" class="btn btn-primary">返回清單</a>
</div>
</body>
</html>
