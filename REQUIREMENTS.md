# 待辦事件應用程式 — 需求設計規格說明書

## 1. 專案概述

| 項目 | 說明 |
|------|------|
| 專案名稱 | 待辦事件應用程式（Todo Application） |
| 技術棧 | Java、JSP、Servlet、Maven、JDBC |
| 架構模式 | MVC（Model-View-Controller） |
| 容器 | Apache Tomcat 9.x |
| Java 版本 | Java 8 以上 |
| 資料庫 | 內建記憶體儲存（可擴充至 MySQL） |

---

## 2. 功能需求

### 2.1 新增待辦事項（Create）
- 使用者可在新增頁面輸入待辦事項標題與描述。
- 點選「新增」後，系統儲存該事項並跳轉至清單頁面。
- 欄位驗證：標題不得為空。

### 2.2 查詢待辦清單（Read）
- 系統在首頁展示所有待辦事項清單。
- 每筆資料顯示：序號、標題、描述、狀態（未完成／已完成）、操作按鈕。

### 2.3 修改待辦事項（Update）
- 使用者可點選「編輯」進入修改頁面。
- 可修改標題、描述及狀態（勾選完成）。
- 點選「儲存」後更新資料並跳轉至清單頁面。

### 2.4 刪除待辦事項（Delete）
- 使用者可點選「刪除」按鈕移除待辦事項。
- 系統顯示確認提示，確認後刪除並重新整理清單。

### 2.5 切換完成狀態（Toggle）
- 使用者可在清單頁面直接切換待辦事項的完成狀態。

---

## 3. 非功能需求

| 需求類型 | 說明 |
|----------|------|
| 效能 | 頁面回應時間 ≤ 2 秒 |
| 安全性 | 防止 XSS（JSP 使用 JSTL `<c:out>` 輸出）、防止 CSRF（表單 Token） |
| 可維護性 | 遵循 MVC 分層，各層職責清晰分離 |
| 擴充性 | DAO 介面化，方便切換資料庫實作 |
| 相容性 | 支援主流瀏覽器（Chrome、Firefox、Edge） |

---

## 4. 系統架構

### 4.1 MVC 架構說明

```
瀏覽器 (Browser)
    │  HTTP Request
    ▼
┌─────────────────────────────┐
│     Controller 層            │
│   TodoServlet.java          │  ← 負責接收請求、呼叫 DAO、轉發至 View
└───────────┬─────────────────┘
            │                 │
     呼叫    │          forward/redirect
            ▼                 ▼
┌───────────────────┐  ┌───────────────────┐
│   Model 層         │  │   View 層          │
│ TodoItem.java     │  │ list.jsp          │
│ TodoDAO.java      │  │ add.jsp           │
│ (資料存取物件)     │  │ edit.jsp          │
└───────────────────┘  └───────────────────┘
```

### 4.2 請求流程

```
使用者操作 → Servlet (Controller) → DAO (Model) → JSP (View) → 使用者
```

---

## 5. 類別設計

### 5.1 Model 層

#### `TodoItem.java`
| 欄位 | 型態 | 說明 |
|------|------|------|
| id | int | 唯一識別碼（自動遞增） |
| title | String | 待辦標題（必填） |
| description | String | 待辦描述（選填） |
| completed | boolean | 完成狀態（預設 false） |
| createdAt | Date | 建立時間 |

**方法：**
- `getId()`, `setId(int)`
- `getTitle()`, `setTitle(String)`
- `getDescription()`, `setDescription(String)`
- `isCompleted()`, `setCompleted(boolean)`
- `getCreatedAt()`, `setCreatedAt(Date)`

#### `TodoDAO.java`（介面）
| 方法 | 說明 |
|------|------|
| `List<TodoItem> findAll()` | 取得所有待辦事項 |
| `TodoItem findById(int id)` | 依 ID 查詢 |
| `void add(TodoItem item)` | 新增待辦事項 |
| `void update(TodoItem item)` | 修改待辦事項 |
| `void delete(int id)` | 刪除待辦事項 |

#### `InMemoryTodoDAO.java`（實作）
- 使用 `List<TodoItem>` 作為記憶體儲存。
- 執行緒安全（使用 `synchronized`）。

### 5.2 Controller 層

#### `TodoServlet.java`
- URL Mapping：`/todos`
- 支援 HTTP 方法：`GET`、`POST`
- 透過 `action` 參數區分操作：

| action 值 | HTTP 方法 | 說明 |
|-----------|-----------|------|
| （無／list） | GET | 顯示待辦清單 |
| add | GET | 顯示新增表單 |
| add | POST | 處理新增邏輯 |
| edit | GET | 顯示修改表單 |
| edit | POST | 處理修改邏輯 |
| delete | POST | 處理刪除邏輯 |
| toggle | POST | 切換完成狀態 |

### 5.3 View 層（JSP）

| 檔案 | 說明 |
|------|------|
| `list.jsp` | 顯示所有待辦事項清單、完成/未完成狀態、操作按鈕 |
| `add.jsp` | 新增待辦事項表單頁 |
| `edit.jsp` | 修改待辦事項表單頁 |

---

## 6. 資料庫設計（可選，擴充至 MySQL）

```sql
CREATE TABLE todo_items (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    title       VARCHAR(200)  NOT NULL,
    description TEXT,
    completed   TINYINT(1)    NOT NULL DEFAULT 0,
    created_at  DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP
);
```

---

## 7. URL 設計

| URL | 方法 | 說明 |
|-----|------|------|
| `/todos` | GET | 顯示待辦清單 |
| `/todos?action=add` | GET | 新增表單頁 |
| `/todos?action=add` | POST | 提交新增表單 |
| `/todos?action=edit&id={id}` | GET | 編輯表單頁 |
| `/todos?action=edit` | POST | 提交編輯表單 |
| `/todos?action=delete` | POST | 刪除待辦事項 |
| `/todos?action=toggle` | POST | 切換完成狀態 |

---

## 8. 錯誤處理

| 情境 | 處理方式 |
|------|----------|
| 標題為空 | Servlet 驗證，回傳錯誤訊息至 JSP |
| ID 不存在 | 回傳 404 錯誤頁面 |
| 伺服器錯誤 | 回傳 500 錯誤頁面 |

---

## 9. 安全性設計

- **XSS 防護**：所有使用者輸入透過 JSTL `<c:out value="..."/>` 輸出，自動跳脫 HTML 特殊字元。
- **輸入驗證**：Servlet 對所有 POST 輸入進行伺服器端驗證（非空、長度限制）。
- **重新導向**：POST 操作完成後使用 `sendRedirect` 避免重複提交（Post/Redirect/Get 模式）。

---

## 10. 專案目錄結構

```
todo-app/
├── pom.xml                          # Maven 設定
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/todoapp/
    │   │       ├── model/
    │   │       │   ├── TodoItem.java
    │   │       │   ├── TodoDAO.java
    │   │       │   └── InMemoryTodoDAO.java
    │   │       └── controller/
    │   │           └── TodoServlet.java
    │   └── webapp/
    │       ├── WEB-INF/
    │       │   └── web.xml
    │       ├── css/
    │       │   └── style.css
    │       └── views/
    │           ├── list.jsp
    │           ├── add.jsp
    │           └── edit.jsp
    └── test/
        └── java/
            └── com/todoapp/
                └── InMemoryTodoDAOTest.java
```
