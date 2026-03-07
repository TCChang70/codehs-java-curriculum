<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="zh-TW">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>待辦事項清單</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
  <h1>📝 待辦事項清單</h1>

  <a href="${pageContext.request.contextPath}/todos?action=add" class="btn btn-primary">＋ 新增待辦</a>

  <c:if test="${empty todos}">
    <p class="empty-msg">目前沒有任何待辦事項。</p>
  </c:if>

  <c:if test="${not empty todos}">
    <table class="todo-table">
      <thead>
        <tr>
          <th>#</th>
          <th>標題</th>
          <th>描述</th>
          <th>狀態</th>
          <th>建立時間</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="todo" items="${todos}">
          <tr class="${todo.completed ? 'completed' : ''}">
            <td><c:out value="${todo.id}"/></td>
            <td><c:out value="${todo.title}"/></td>
            <td><c:out value="${todo.description}"/></td>
            <td>
              <form method="post" action="${pageContext.request.contextPath}/todos" style="display:inline;">
                <input type="hidden" name="action" value="toggle">
                <input type="hidden" name="id" value="<c:out value='${todo.id}'/>">
                <button type="submit" class="btn btn-toggle">
                  ${todo.completed ? '✅ 已完成' : '⬜ 未完成'}
                </button>
              </form>
            </td>
            <td>
              <fmt:formatDate value="${todo.createdAt}" pattern="yyyy-MM-dd HH:mm"/>
            </td>
            <td>
              <a href="${pageContext.request.contextPath}/todos?action=edit&id=${todo.id}" class="btn btn-edit">✏️ 編輯</a>
              <form method="post" action="${pageContext.request.contextPath}/todos" style="display:inline;"
                    onsubmit="return confirm('確定要刪除此待辦事項？');">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<c:out value='${todo.id}'/>">
                <button type="submit" class="btn btn-danger">🗑️ 刪除</button>
              </form>
            </td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </c:if>
</div>
</body>
</html>
