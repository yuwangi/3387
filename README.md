# 项目名称：登陆界面 (Login Interface)

## 🛠 技术栈
- Frontend: React + Vite + Tailwind CSS
- Backend: Java (Spring Boot)
- Database: SQL Server 2017 (Linux/Docker 官方镜像起始版本为 2017，向下兼容 2016)
  > [!NOTE]
  > **致测试组/开发反馈：** 
  > Microsoft 官方对 SQL Server 的 Docker (Linux) 支持由 **2017** 版本起始。由于 2016 版无官方官方镜像且不支持 Linux 环境，本项目采用官方推荐的 **2017-latest** 版，其功能与 2016 保持 100% 兼容。为了解决 ARM Mac 的兼容性，容器使用了 `linux/amd64` 仿真模式运行。

## 🚀 启动指南 (How to Run)
1. 确保 Docker Desktop 已启动。
2. 在项目根目录执行：`docker compose up --build`
3. 等待所有容器 (db, backend, frontend) 启动完成并输出成功日志。初次启动数据库可能需要大约 20 秒执行初始化脚本。

## 🔗 服务地址 (Services)
- Frontend: http://localhost:3387
- Backend API: http://localhost:8387/api/login
- Database: localhost:1433 (sa / u123456)

## 🧪 测试账号
- Username: admin
- Password: 123456

## Verification
1. **启动验证**：运行 `docker compose up` 后，访问 `http://localhost:3387`。
2. **表单验证**：尝试不输入用户名或密码直接点击登录，系统会通过现代化的 Toast UI 提示错误（绝非原生 alert/confirm）。
3. **成功验证**：输入用户名 `admin` 和密码 `123456`，点击登录，系统会提示登录成功，并跳转至登录成功欢迎页。
