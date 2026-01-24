# 投票系統

本專案採取前後端分離，使用三層式架構
* Web Server
    * 使用Vite作為Web Server，負責服務Vue.js建構前端
    * 負責託管與回應前端靜態資源
    * 透過Axios發送非同步請求與後端溝通

* Application Server
    * 使用Java Spring Boot
    * 負責業務邏輯運算
    * 使用@Valid驗證，@Transactional交易控制
* 關聯式資料庫
    * 使用Oracle
    * 負責資料持久儲存與資料操作
    * 透過Stored Procedure操作資料，確保資料一致性與安全性

## 專案結構說明
* `backend/`: Spring Boot 應用程式
* `frontend/`: Vue.js 應用程式
* `DB/`: DDL、DML以及相關指令

## 前端

### 技術

* 語言 : JavaScript 
* 框架 : Vue
* 通訊 : Axios

### 功能
1. 投票者頁面
    * 可自訂義用戶名稱
    * 可多選投票項目，不可重複單一項目
2. 後臺管理頁面
    * 可增加投票項目
    * 更新投票項目名稱
    * 刪除投票項目
### 資安
1. XSS : 
    * 使用者輸入後檢查是否包含特殊符號
    * 來自後端的資料使用{{}}顯示

## 後端

### 技術

* 語言 : Java 
* 框架 : Spring boot
* 資料庫 : Oracle

### 功能
1. 新增投票項目
2. 查看投票票數
3. 查看使用者投票紀錄
4. 同時對同item投票避免鎖死

### 資安
1. SQL injection
    * 不使用字串相接合成SQL指令
    * 使用@Procedure進行參數綁定
    * 資料庫使用Stored Procedure，確保參數只是普通資料
2. XSS : 
    * 使用正規表達式，確保前端傳來的特殊符號無法進入後端資料庫中

### 後端分層設計
| 層級 | 元件 | 說明 |
| :--- | :--- | :--- |
| **展示層 (Controller)** | `VotingController` | 接收 HTTP 請求，驗證參數格式，回傳 JSON 結果。 |
| **業務層 (Service)** | `VotingService` | 處理投票規則邏輯，協調資料層操作。 |
| **資料層 (Repository)** | `VotingItemRepository` | 透過 Spring Data JPA 呼叫 Oracle Stored Procedure。 |
| **共用層 (Shared)** | `DTO`, `Config` | 定義資料傳輸物件與全域設定 (如 Security, CORS)。 |

## 本地部署步驟
1. 環境需求
    * 在開始之前，請確保您的電腦已安裝以下工具：
    * **JDK**: 17 或以上版本
    * **Node.js**: 18.0.0 或以上版本
    * **Database**: Oracle Database
    * **DB Tool**: DBeaver (用於執行 Stored Procedure)
    * **Docker Desktop**:Docker version 29.1.3

2. 執行Docker安裝Oracle指令，預設名稱oracle-db，Port:1521，密碼:secret
`docker run -d --name oracle-db -p 1521:1521 -e ORACLE_PASSWORD=secret gvenzl/oracle-xe`

3. 使用DBeaver連線建立DDL
    * 連線資訊:
        * Host: localhost
        * Port: 1521
        * Database (SID): XE (這是 Express Edition 預設的 ID)
        * Username: SYSTEM (預設管理員帳號)
        * Password: secret (剛剛在 Docker 指令裡設定的密碼)
4. 建立DDL、DML
    * 在DB資料夾中schema.sql有指令，可複製貼上DBeaver中的Script並執行，確保資料庫有對應表格以及Stored Procedure

5. 啟動Application Server
    * 進入backend資料夾中，在terminal中輸入
    * `./mvnw spring-boot:run`
    * 當看到 `Started Application in ... seconds` 即代表後端已在 `http://localhost:8080` 啟動。
    * 預設管理員帳號為 admin 密碼為 123

5. 啟動Web Server
    * 進入frontend資料夾中，在terminal中輸入 `npm install`
    * 再輸入 `npm run dev`
    * 點擊終端機顯示的網址`http://localhost:5173`進入投票系統首頁。
    * 後端操作網址`http://localhost:5173/admin`進入後台系統。
## Demo 影片
[![IMAGE ALT TEXT](http://img.youtube.com/vi/"oN3BuH4UAqU"/0.jpg)](https://www.youtube.com/watch?v="oN3BuH4UAqU" "投票系統Demo")
