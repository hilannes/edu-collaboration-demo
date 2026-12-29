# 源码说明

这里是演示版的后台代码，只包含在开源框架 RuoYi 之外新增和改动的部分，不重复存放 RuoYi 的全部源码。

代码主要由 Codex 等 AI 编程工具生成。需求、模块划分、权限规则和验收标准由我确定。

## 目录

| 目录 | 内容 |
|---|---|
| `overlay/` | 新增的 129 个文件，目录结构和 RuoYi 一致，复制过去即可 |
| `patches/` | 对 RuoYi 原有 10 个文件的改动，共 3 个补丁 |
| `sql/01_schema.sql` | 14 张业务表、字典、菜单、角色 |
| `sql/02_demo_data.sql` | 虚构的演示数据 |

三个补丁的内容：

| 补丁 | 改动 |
|---|---|
| `01-workbench.patch` | 首页改为工作台，按角色显示待办和统计 |
| `02-pages.patch` | 登录、注册和主框架页面的标题与文字，菜单展开逻辑 |
| `03-config.patch` | 系统名称、日志目录 |

## 基于哪个版本

RuoYi 4.8.3，上游提交 `45890b4641c2e7e2989aa1f518b09cf187b4af7b`，2026-04-16。换成别的版本，补丁可能无法直接应用。

## 合并步骤

假设 `edu-collaboration-demo` 和 `RuoYi` 两个目录放在一起：

```bash
git clone https://github.com/yangzongzhuan/RuoYi.git
cd RuoYi
git checkout 45890b4641c2e7e2989aa1f518b09cf187b4af7b
cp -r ../edu-collaboration-demo/source/overlay/. .
git apply ../edu-collaboration-demo/source/patches/*.patch
```

数据库按顺序执行三个脚本，库名和口令在 `application-druid.yml` 里改成自己的：

```bash
mysql ry < sql/ry_20260319.sql
mysql ry < ../edu-collaboration-demo/source/sql/01_schema.sql
mysql ry < ../edu-collaboration-demo/source/sql/02_demo_data.sql
```

之后按 RuoYi 的文档编译启动。演示账号默认停用且没有密码，先用 RuoYi 自带的管理员登录，在用户管理里重置密码并启用：

| 账号 | 角色 |
|---|---|
| `office01` | 教务业务专员 |
| `college01` 至 `college08` | 学院业务联络员 |
| `seal01` | 用印管理员 |

## 验证到什么程度

2026-12-29 整理公开版时：

- 补丁能在上述提交上干净应用，新增文件不会覆盖 RuoYi 原有文件；
- 两份脚本用 SQLite 模拟执行过，没有报错，菜单、权限和字典与整理前一致；
- **没有重新编译，也没有在 MySQL 上实际执行**，因为整理时的电脑没有 Java 和 MySQL。

为了公开做过的调整：

- 演示数据全部重写为虚构内容；
- 去掉一个读取本机材料目录的接口，以及依赖它的在线预览对接；
- 去掉工作台上指向内部文档的一栏。

## 已知不足

这些问题在代码里仍然存在，网页演示里对第 1、2、3 条做了重新设计，见 [优化取舍](../docs/design-decisions.md)。

1. 预审只判断有没有上传文件，不检查必交项和格式。
2. 退回后，学院上传任意一个文件，状态就回到待审核，退回原因同时被清空。
3. 没有应交单位的概念，算不出谁没交。
4. 归档只在提交记录上写编号，不会自动在档案中心新增记录。
5. 工作台的统计没有按学院过滤，学院账号能看到全校的汇总数字和退回事项标题。
6. 申报入口只看开放或关闭，不判断截止时间。
7. 审核和退回的接口不校验当前状态，只靠页面隐藏按钮，已归档的记录仍可能通过接口被退回。
