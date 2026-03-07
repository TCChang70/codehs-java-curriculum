<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="zh-TW">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>編輯待辦事項</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
  <h1>✏️ 編輯待辦事項</h1>

  <c:if test="${not empty error}">
    <div class="alert alert-error"><c:out value="${error}"/></div>
  </c:if>

  <form method="post" action="${pageContext.request.contextPath}/todos">
    <input type="hidden" name="action" value="edit">
    <input type="hidden" name="id" value="<c:out value='${todo.id}'/>">

    <div class="form-group">
      <label for="title">標題 <span class="required">*</span></label>
      <input type="text" id="title" name="title" class="form-control"
             maxlength="200" required value="<c:out value='${todo.title}'/>">
    </div>

    <div class="form-group">
      <label for="description">描述</label>
      <textarea id="description" name="description" class="form-control" rows="4"><c:out value="${todo.description}"/></textarea>
    </div>

    <div class="form-group">
      <label class="checkbox-label">
        <input type="checkbox" name="completed" ${todo.completed ? 'checked' : ''}>
        已完成
      </label>
    </div>

    <div class="form-actions">
      <button type="submit" class="btn btn-primary">儲存</button>
      <a href="${pageContext.request.contextPath}/todos" class="btn btn-secondary">取消</a>
    </div>
  </form>
</div>
</body>
</html>
