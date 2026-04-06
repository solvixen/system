# 医院管理系统 - 项目介绍

## 一、项目概述

本项目是一个基于 SSM（Spring + Spring MVC + MyBatis）框架开发的医院业务管理系统，旨在为医院提供便捷的数字化管理解决方案。系统实现了患者管理、医生排班、在线预约等核心功能，通过角色权限隔离确保数据安全。

## 二、技术架构

### 后端技术
| 技术 | 版本 | 用途 |
|------|------|------|
| Spring | 5.2.22 | IoC容器、事务管理 |
| Spring MVC | 5.2.22 | Web层框架 |
| MyBatis | 3.5.9 | ORM持久层框架 |
| MySQL | 8.0 | 关系型数据库 |
| Druid | 1.2.8 | 数据库连接池 |

### 前端技术
| 技术 | 用途 |
|------|------|
| JSP | 视图层渲染 |
| jQuery | DOM操作、Ajax请求 |
| Ajax | 异步数据交互 |

### 服务器与工具
- **Web服务器**：Apache Tomcat 9.0
- **构建工具**：Maven 3.8+
- **JDK版本**：1.8

## 三、核心功能模块

### 1. 用户管理模块
- 用户登录/登出
- 三角色：管理员、医生、患者
- 基于拦截器的权限隔离

### 2. 患者模块
- 在线预约挂号
- 查看预约记录
- 取消预约申请

### 3. 医生模块
- 排班申请提交
- 查看个人排班表
- 查看预约患者列表

### 4. 管理员模块
- 医生排班申请审核
- 患者预约申请审核
- 数据统计报表

## 四、系统角色与权限

| 角色 | 权限范围 | 主要功能 |
|------|----------|----------|
| 管理员 | 全部功能 | 审核排班、审核预约、查看统计 |
| 医生 | 医生相关 | 申请排班、查看预约患者 |
| 患者 | 患者相关 | 在线预约、查看/取消预约 |

## 五、业务流程

### 在线预约流程
患者登录 → 选择科室 → 选择日期 → 查询排班 → 选择医生 → 提交预约 → 等待审核


### 排班申请流程
医生登录 → 填写排班信息 → 提交申请 → 管理员审核 → 审核通过/拒绝


### 预约审核流程
患者提交预约 → 管理员查看待审列表 → 确认/拒绝预约 → 状态更新


## 六、数据库设计

### 核心数据表

| 表名 | 说明 | 主要字段 |
|------|------|----------|
| user | 用户表 | id, username, password, role, real_name |
| department | 科室表 | id, dept_name, description |
| doctor_schedule | 医生排班表 | id, doctor_id, schedule_date, time_slot, status |
| appointment | 预约记录表 | id, patient_id, schedule_id, status, symptom |

### 表关系图
user (医生) ←→ doctor_schedule ←→ appointment → user (患者)
↓
department


## 七、项目特色

### 1. 异步交互体验
- 使用 jQuery + Ajax 实现无刷新页面操作
- 预约申请、排班申请实时提交
- 状态更新无需刷新整个页面

### 2. 完善的权限控制
- 基于 Spring MVC 拦截器实现
- 登录拦截：未登录用户自动跳转登录页
- 角色拦截：根据URL路径自动验证角色权限

### 3. 审批流程管理
- 排班申请：医生提交 → 管理员审批
- 预约申请：患者提交 → 管理员确认
- 支持审批意见填写

### 4. 号源管理
- 自动检查号源是否充足
- 确认预约时自动扣减号源
- 防止超约

## 八、部署说明

### 环境要求
- JDK 1.8+
- MySQL 8.0+
- Tomcat 9.0+
- Maven 3.8+

### 快速部署

```bash
# 1. 创建数据库并执行SQL脚本
mysql -u root -p < src/main/resources/database.sql

# 2. 修改数据库配置
# 编辑 src/main/resources/jdbc.properties
jdbc.password=你的MySQL密码

# 3. Maven打包
mvn clean package（在idea中使用maven进行clean，compile和package）

# 4. 部署到Tomcat
cp target/hospital.war $CATALINA_HOME/webapps/

# 5. 启动Tomcat
$CATALINA_HOME/bin/startup.sh

# 6.访问地址
http://localhost:8080/hospital/
```

##  九、测试账号

| 角色 | 用户名 | 密码 |
|------|------|----------|
| 管理员 | admin| 123456 |
| 医生 | doctor1 | 123456 |
| 医生 | doctor2 | 123456 |
| 患者 | patient1 | 123456 |
| 患者 | patient2 | 123456 |

##  十、已知问题

### 当前待修复问题
URL映射404：/patient/schedules 路径暂无对应的Controller方法  
spring未能扫描到患者控制层

##  十一、项目总结

本项目是一个功能完整的医院业务管理系统，涵盖了医院日常运营中的核心业务流程。系统采用成熟的 SSM 框架，代码结构清晰，具有良好的可维护性和扩展性。通过拦截器实现权限控制，使用 Ajax 提升用户体验，是一套适合学习和二次开发的企业级 Web 应用。





