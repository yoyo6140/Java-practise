## 學習紀錄

### 12/8（二）環境建置 + 第 1 課
- 用 start.spring.io 建立專案，IntelliJ 設定 JDK 25
- 認識專案結構：pom.xml、Maven、src、target
- 寫第一個 Controller：GET /api/hello、/api/user

### 12/9（三）第 1 課作業 + OOP 觀念 + 第 2 課
- 完成 POST /api/echo（@RequestBody）
- 理解 record、class、static、建構子、this
- 第 2 課：拆出 UserService，學會依賴注入（DI）

### 12/10（四）第 2 課作業 + 第 3 課
- 完成 GET /api/users/{name}（@PathVariable、for 迴圈）
- 第 3 課：用 Docker 開 PostgreSQL，接上 Spring Data JPA
- 新增 UserEntity、UserRepository，資料重啟後不會消失

### 12/11（五）第 4、5 課 + Git
- 第 4 課：404 錯誤處理、@Valid 參數驗證、名字重複回 409
- 第 5 課：加上 Swagger API 文件
- 把專案推到 GitHub