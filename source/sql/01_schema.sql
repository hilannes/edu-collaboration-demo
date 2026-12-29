-- 教务协同管理系统演示版：表结构、字典、菜单与角色
-- 使用方法：先在空库执行 RuoYi 4.8.3 自带的 sql/ry_20260319.sql，再执行本文件。
-- 本文件由开发过程中的多份增量脚本合并而成，只含结构和基础配置，不含业务数据。

set names utf8mb4;

-- 一、业务表，共 14 张

drop table if exists edu_org;
create table edu_org (
  org_id           bigint(20)      not null auto_increment    comment '机构ID',
  org_name         varchar(100)    not null                   comment '机构名称',
  short_name       varchar(50)     default ''                 comment '机构简称',
  org_type         char(1)         not null                   comment '机构类型（1学院 2教学科研机构 3附属机构 4委员会）',
  leader           varchar(50)     default ''                 comment '负责人',
  phone            varchar(30)     default ''                 comment '联系电话',
  email            varchar(100)    default ''                 comment '邮箱',
  order_num        int(4)          default 0                  comment '显示顺序',
  status           char(1)         default '0'                comment '状态（0正常 1停用）',
  create_by        varchar(64)     default ''                 comment '创建者',
  create_time      datetime                                  comment '创建时间',
  update_by        varchar(64)     default ''                 comment '更新者',
  update_time      datetime                                  comment '更新时间',
  remark           varchar(500)    default null               comment '备注',
  primary key (org_id),
  unique key uk_edu_org_name (org_name)
) engine=innodb auto_increment=100 comment = '教学科研机构表';

drop table if exists edu_org_contact;
create table edu_org_contact (
  contact_id       bigint(20)      not null auto_increment    comment '联系人ID',
  org_id           bigint(20)      not null                   comment '机构ID',
  contact_name     varchar(50)     not null                   comment '联系人姓名',
  duty             varchar(50)     default ''                 comment '职务',
  mobile           varchar(30)     default ''                 comment '手机号',
  email            varchar(100)    default ''                 comment '邮箱',
  material_admin   char(1)         default 'N'                comment '是否材料对接人（Y是 N否）',
  login_name       varchar(50)     default ''                 comment '绑定登录账号',
  status           char(1)         default '0'                comment '状态（0正常 1停用）',
  create_by        varchar(64)     default ''                 comment '创建者',
  create_time      datetime                                  comment '创建时间',
  update_by        varchar(64)     default ''                 comment '更新者',
  update_time      datetime                                  comment '更新时间',
  remark           varchar(500)    default null               comment '备注',
  primary key (contact_id),
  key idx_edu_contact_org (org_id)
) engine=innodb auto_increment=100 comment = '机构联系人及对接账号表';

drop table if exists edu_material_batch;
create table edu_material_batch (
  batch_id         bigint(20)      not null auto_increment    comment '批次ID',
  batch_title      varchar(150)    not null                   comment '申报标题',
  batch_type       char(1)         not null                   comment '申报类别（1教改项目 2教学成果奖 3教材建设 4课程建设 5其他材料）',
  start_time       datetime        not null                   comment '开放时间',
  end_time         datetime        not null                   comment '截止时间',
  required_items   text            not null                   comment '材料清单',
  template_url     varchar(255)    default ''                 comment '模板地址',
  precheck_rule    text                                      comment '预审规则说明',
  status           char(1)         default '0'                comment '状态（0开放 1关闭）',
  create_by        varchar(64)     default ''                 comment '创建者',
  create_time      datetime                                  comment '创建时间',
  update_by        varchar(64)     default ''                 comment '更新者',
  update_time      datetime                                  comment '更新时间',
  remark           varchar(500)    default null               comment '备注',
  primary key (batch_id)
) engine=innodb auto_increment=100 comment = '材料申报批次表';

drop table if exists edu_material_submission;
create table edu_material_submission (
  submission_id    bigint(20)      not null auto_increment    comment '提交ID',
  batch_id         bigint(20)      not null                   comment '批次ID',
  org_id           bigint(20)      not null                   comment '机构ID',
  submitter        varchar(50)     not null                   comment '提交人',
  contact_phone    varchar(30)     default ''                 comment '联系方式',
  file_count       int(4)          default 0                  comment '文件数量',
  attachment_url   varchar(500)    not null default ''        comment '文件登记地址',
  submit_time      datetime                                  comment '提交时间',
  precheck_status  char(1)         default '0'                comment '预审状态（0未预审 1通过 2异常）',
  precheck_result  varchar(500)    default ''                 comment '预审结果',
  audit_status     char(1)         default '1'                comment '审核状态（0待提交 1待审核 2退回修改 3审核通过 4已归档）',
  return_reason    varchar(500)    default ''                 comment '退回原因',
  archive_code     varchar(80)     default ''                 comment '归档编号',
  create_by        varchar(64)     default ''                 comment '创建者',
  create_time      datetime                                  comment '创建时间',
  update_by        varchar(64)     default ''                 comment '更新者',
  update_time      datetime                                  comment '更新时间',
  remark           varchar(500)    default null               comment '备注',
  primary key (submission_id),
  key idx_edu_submission_batch (batch_id),
  key idx_edu_submission_org (org_id)
) engine=innodb auto_increment=100 comment = '材料提交记录表';

drop table if exists edu_material_file;
create table edu_material_file (
  file_id         bigint(20)      not null auto_increment    comment '文件ID',
  batch_id        bigint(20)      not null                   comment '申报批次ID',
  submission_id   bigint(20)      not null                   comment '提交记录ID',
  item_id         bigint(20)      default null               comment '材料清单ID',
  original_name   varchar(255)    not null                   comment '原始文件名',
  stored_name     varchar(255)    default ''                 comment '存储文件名',
  file_path       varchar(500)    not null                   comment '文件路径',
  file_size       bigint(20)      default 0                  comment '文件大小',
  file_type       varchar(50)     default ''                 comment '文件类型',
  upload_by       varchar(64)     default ''                 comment '上传人',
  upload_time     datetime                                  comment '上传时间',
  status          char(1)         default '0'                comment '状态（0正常 1锁定 2已删除 3仅登记）',
  source_module   varchar(50)     default '材料申报'          comment '来源模块',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime                                  comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime                                  comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (file_id),
  key idx_edu_material_file_submission (submission_id),
  key idx_edu_material_file_batch (batch_id)
) engine=innodb auto_increment=100 comment = '材料申报附件表';

drop table if exists edu_seal_apply;
create table edu_seal_apply (
  apply_id        bigint(20)      not null auto_increment    comment '申请ID',
  apply_title     varchar(150)    not null                   comment '申请标题',
  org_id          bigint(20)      not null                   comment '申请机构ID',
  applicant       varchar(50)     not null                   comment '申请人',
  contact_phone   varchar(30)     default ''                 comment '联系方式',
  seal_type       char(1)         not null                   comment '用印类型（1教务处公章 2教务处证明章 3其他）',
  use_reason      text            not null                   comment '用印事由',
  receive_unit         varchar(120) default '' comment '接收单位/抬头',
  handle_item          varchar(150) default '' comment '办理事项',
  material_name        varchar(150) default '' comment '材料名称',
  copies               int default 1 comment '份数',
  purpose_desc         varchar(500) default '' comment '用途说明',
  letter_code          varchar(80) default '' comment '介绍信编号',
  letter_content       text comment '介绍信正文',
  letter_generate_time datetime comment '介绍信生成时间',
  valid_until          date comment '有效期',
  material_url    varchar(255)    default ''                 comment '文件登记地址',
  report_url      varchar(255)    default ''                 comment '介绍信预览地址',
  apply_time      datetime                                  comment '申请时间',
  audit_status    char(1)         default '1'                comment '审核状态（0草稿 1待审核 2退回修改 3审核通过 4已领取/已办理）',
  audit_by        varchar(64)     default ''                 comment '审核人',
  audit_time      datetime                                  comment '审核时间',
  return_reason   varchar(500)    default ''                 comment '退回原因',
  seal_manager    varchar(64)     default ''                 comment '用印管理员',
  seal_time       datetime                                  comment '用印时间',
  pickup_time          datetime comment '领取/办理时间',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime                                  comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime                                  comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (apply_id),
  key idx_edu_seal_org (org_id)
) engine=innodb auto_increment=100 comment = '教务处用印申请表';

drop table if exists edu_meeting;
create table edu_meeting (
  meeting_id        bigint(20)      not null auto_increment    comment '会议ID',
  meeting_title     varchar(150)    not null                   comment '会议主题',
  meeting_type      char(1)         not null                   comment '会议类型（1工作会议 2评审会议 3培训活动 4宣传拍摄 5其他）',
  start_time        datetime        not null                   comment '开始时间',
  end_time          datetime                                  comment '结束时间',
  location          varchar(100)    default ''                 comment '地点',
  host_dept         varchar(50)     default ''                 comment '主办科室',
  owner             varchar(50)     default ''                 comment '负责人',
  attendee_scope    varchar(500)    default ''                 comment '参会范围',
  prepare_items     text                                      comment '筹备事项',
  material_pack_url varchar(255)    default ''                 comment '会议文件登记',
  sign_url          varchar(255)    default ''                 comment '签到表地址',
  follow_tasks      text                                      comment '会后任务',
  status            char(1)         default '0'                comment '状态（0筹备中 1已发布 2已完成 3已取消）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                  comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                  comment '更新时间',
  remark            varchar(500)    default null               comment '备注',
  primary key (meeting_id)
) engine=innodb auto_increment=100 comment = '教务处会议活动表';

drop table if exists edu_project;
create table edu_project (
  project_id          bigint(20)      not null auto_increment    comment '项目ID',
  project_name        varchar(150)    not null                   comment '项目名称',
  project_type        char(1)         not null                   comment '项目类型（1教改项目 2课程建设 3教材建设 4教学成果奖 5其他）',
  project_level       char(1)         default '1'                comment '项目级别（1校级 2省级 3国家级 4其他）',
  org_id              bigint(20)      not null                   comment '所属机构ID',
  leader              varchar(50)     not null                   comment '负责人',
  contact_phone       varchar(30)     default ''                 comment '联系方式',
  project_year        varchar(4)      default ''                 comment '立项年度',
  start_date          date                                      comment '立项日期',
  plan_end_date       date                                      comment '计划结项日期',
  source_batch_id     bigint(20)      default null               comment '来源申报批次ID',
  status              char(1)         default '0'                comment '项目状态（0储备 1已立项 2在研 3中期检查 4已结项 5终止）',
  achievement_summary text                                      comment '成果摘要',
  archive_code        varchar(80)     default ''                 comment '档案编号',
  create_by           varchar(64)     default ''                 comment '创建者',
  create_time         datetime                                  comment '创建时间',
  update_by           varchar(64)     default ''                 comment '更新者',
  update_time         datetime                                  comment '更新时间',
  remark              varchar(500)    default null               comment '备注',
  primary key (project_id),
  key idx_edu_project_org (org_id),
  key idx_edu_project_batch (source_batch_id)
) engine=innodb auto_increment=100 comment = '教研项目管理表';

drop table if exists edu_notice_task;
create table edu_notice_task (
  notice_id          bigint(20)      not null auto_increment    comment '通知ID',
  notice_title       varchar(150)    not null                   comment '通知标题',
  notice_type        char(1)         not null                   comment '通知类型（1材料通知 2会议通知 3工作提醒 4统计报送 5其他）',
  publish_time       datetime                                  comment '发布时间',
  deadline           datetime                                  comment '截止时间',
  content_summary    text                                      comment '内容摘要',
  attachment_url     varchar(255)    default ''                 comment '通知文件登记',
  status             char(1)         default '0'                comment '状态（0草稿 1已发布 2已关闭）',
  create_by          varchar(64)     default ''                 comment '创建者',
  create_time        datetime                                  comment '创建时间',
  update_by          varchar(64)     default ''                 comment '更新者',
  update_time        datetime                                  comment '更新时间',
  remark             varchar(500)    default null               comment '备注',
  primary key (notice_id)
) engine=innodb auto_increment=100 comment = '教务处通知任务表';

drop table if exists edu_notice_receipt;
create table edu_notice_receipt (
  receipt_id         bigint(20)      not null auto_increment    comment '回执ID',
  notice_id          bigint(20)      not null                   comment '通知ID',
  org_id             bigint(20)      not null                   comment '接收机构ID',
  receiver           varchar(50)     default ''                 comment '接收人',
  read_status        char(1)         default '0'                comment '阅读状态（0未读 1已读）',
  read_time          datetime                                  comment '阅读时间',
  receipt_status     char(1)         default '0'                comment '回执状态（0待回执 1已回执 2逾期 3无需回执）',
  receipt_time       datetime                                  comment '回执时间',
  receipt_content    text                                      comment '回执内容',
  urge_count         int(4)          default 0                  comment '催办次数',
  last_urge_time     datetime                                  comment '最近催办时间',
  create_by          varchar(64)     default ''                 comment '创建者',
  create_time        datetime                                  comment '创建时间',
  update_by          varchar(64)     default ''                 comment '更新者',
  update_time        datetime                                  comment '更新时间',
  remark             varchar(500)    default null               comment '备注',
  primary key (receipt_id),
  key idx_edu_notice_receipt_notice (notice_id),
  key idx_edu_notice_receipt_org (org_id)
) engine=innodb auto_increment=100 comment = '教务处通知回执表';

drop table if exists edu_archive;
create table edu_archive (
  archive_id          bigint(20)      not null auto_increment    comment '档案ID',
  archive_title       varchar(150)    not null                   comment '档案名称',
  archive_type        char(1)         not null                   comment '档案类型（1申报材料 2会议资料 3用印材料 4项目成果 5通知附件 6其他）',
  source_type         char(1)         not null                   comment '来源业务（1材料申报 2用印申请 3会议活动 4项目管理 5通知回执 6手工登记）',
  source_id           bigint(20)      default null               comment '来源业务ID',
  org_id              bigint(20)      default null               comment '所属机构ID',
  archive_year        varchar(4)      default ''                 comment '年度',
  archive_code        varchar(80)     default ''                 comment '档案编号',
  file_url            varchar(255)    default ''                 comment '文件地址',
  storage_location    varchar(150)    default ''                 comment '保管位置',
  archive_time        datetime                                  comment '归档时间',
  status              char(1)         default '0'                comment '归档状态（0待整理 1已归档 2需补充 3已借阅）',
  keywords            varchar(200)    default ''                 comment '关键词',
  create_by           varchar(64)     default ''                 comment '创建者',
  create_time         datetime                                  comment '创建时间',
  update_by           varchar(64)     default ''                 comment '更新者',
  update_time         datetime                                  comment '更新时间',
  remark              varchar(500)    default null               comment '备注',
  primary key (archive_id),
  key idx_edu_archive_org (org_id),
  key idx_edu_archive_source (source_type, source_id),
  key idx_edu_archive_year (archive_year)
) engine=innodb auto_increment=100 comment = '教务处资料档案表';

drop table if exists edu_publicity_material;
create table edu_publicity_material (
  material_id         bigint(20)      not null auto_increment    comment '素材ID',
  material_title      varchar(150)    not null                   comment '素材标题',
  material_type       char(1)         not null                   comment '素材类型（1图片 2视频 3文稿 4新闻稿 5海报 6其他）',
  org_id              bigint(20)      default null               comment '所属机构ID',
  project_id          bigint(20)      default null               comment '关联项目ID',
  collect_date        date                                      comment '采集日期',
  owner               varchar(50)     default ''                 comment '负责人',
  material_url        varchar(255)    default ''                 comment '素材地址',
  publish_channel     varchar(80)     default ''                 comment '发布渠道',
  publish_url         varchar(255)    default ''                 comment '发布地址',
  publish_date        date                                      comment '发布日期',
  status              char(1)         default '0'                comment '状态（0采集中 1待审核 2已通过 3退回修改 4已发布 5已归档）',
  archive_code        varchar(80)     default ''                 comment '关联档案编号',
  keywords            varchar(200)    default ''                 comment '关键词',
  create_by           varchar(64)     default ''                 comment '创建者',
  create_time         datetime                                  comment '创建时间',
  update_by           varchar(64)     default ''                 comment '更新者',
  update_time         datetime                                  comment '更新时间',
  remark              varchar(500)    default null               comment '备注',
  primary key (material_id),
  key idx_edu_publicity_org (org_id),
  key idx_edu_publicity_project (project_id)
) engine=innodb auto_increment=100 comment = '教学宣传素材表';

drop table if exists edu_operation_issue;
create table edu_operation_issue (
  issue_id          bigint(20)      not null auto_increment    comment '工单ID',
  issue_title       varchar(150)    not null                   comment '问题标题',
  issue_type        char(1)         not null                   comment '问题分类（1教学安排 2材料报送 3系统使用 4会议活动 5用印咨询 6其他）',
  org_id            bigint(20)      default null               comment '来源机构ID',
  reporter          varchar(50)     default ''                 comment '反馈人',
  contact_phone     varchar(50)     default ''                 comment '联系方式',
  owner             varchar(50)     default ''                 comment '责任人',
  report_time       datetime                                  comment '反馈时间',
  due_date          date                                      comment '截止时间',
  issue_desc        varchar(500)    default ''                 comment '问题描述',
  handle_result     varchar(500)    default ''                 comment '处理结果',
  close_time        datetime                                  comment '关闭时间',
  status            char(1)         default '0'                comment '状态（0待处理 1处理中 2待确认 3已关闭）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                  comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                  comment '更新时间',
  remark            varchar(500)    default null               comment '备注',
  primary key (issue_id),
  key idx_edu_operation_org (org_id),
  key idx_edu_operation_status (status)
) engine=innodb auto_increment=100 comment = '教学运行简化工单表';

drop table if exists edu_business_log;
create table edu_business_log (
  log_id        bigint(20)      not null auto_increment    comment '记录ID',
  business_type varchar(50)     not null                   comment '业务类型',
  business_id   bigint(20)      not null                   comment '业务ID',
  action_type   varchar(50)     not null                   comment '操作类型',
  operator      varchar(64)     default ''                 comment '操作人',
  operate_time  datetime        default current_timestamp  comment '操作时间',
  action_desc   varchar(500)    default ''                 comment '操作说明',
  remark        varchar(500)    default ''                 comment '备注',
  primary key (log_id),
  key idx_business (business_type, business_id),
  key idx_operate_time (operate_time)
) engine=innodb auto_increment=100 comment='教务业务办理记录';

-- 二、字典

insert into sys_dict_type values(100, '机构类型', 'edu_org_type', '0', 'admin', sysdate(), '', null, '教务业务机构类型');
insert into sys_dict_type values(101, '材料申报类别', 'edu_material_type', '0', 'admin', sysdate(), '', null, '教务处材料申报类别');
insert into sys_dict_type values(102, '申报入口状态', 'edu_batch_status', '0', 'admin', sysdate(), '', null, '材料申报入口开放状态');
insert into sys_dict_type values(103, '材料预审状态', 'edu_precheck_status', '0', 'admin', sysdate(), '', null, '材料基础预审状态');
insert into sys_dict_type values(104, '材料审核状态', 'edu_audit_status', '0', 'admin', sysdate(), '', null, '材料人工审核与归档状态');
insert into sys_dict_type values(105, '用印类型', 'edu_seal_type', '0', 'admin', sysdate(), '', null, '教务处用印类型');
insert into sys_dict_type values(106, '用印申请状态', 'edu_seal_status', '0', 'admin', sysdate(), '', null, '教务处用印申请审核状态');
insert into sys_dict_type values(107, '会议活动类型', 'edu_meeting_type', '0', 'admin', sysdate(), '', null, '教务处会议活动类型');
insert into sys_dict_type values(108, '会议活动状态', 'edu_meeting_status', '0', 'admin', sysdate(), '', null, '教务处会议活动状态');
insert into sys_dict_type values(109, '教研项目类型', 'edu_project_type', '0', 'admin', sysdate(), '', null, '教研项目管理类型');
insert into sys_dict_type values(110, '教研项目级别', 'edu_project_level', '0', 'admin', sysdate(), '', null, '教研项目级别');
insert into sys_dict_type values(111, '教研项目状态', 'edu_project_status', '0', 'admin', sysdate(), '', null, '教研项目生命周期状态');
insert into sys_dict_type values(112, '通知类型', 'edu_notice_type', '0', 'admin', sysdate(), '', null, '教务处通知任务类型');
insert into sys_dict_type values(113, '通知状态', 'edu_notice_status', '0', 'admin', sysdate(), '', null, '教务处通知任务状态');
insert into sys_dict_type values(114, '阅读状态', 'edu_read_status', '0', 'admin', sysdate(), '', null, '通知阅读状态');
insert into sys_dict_type values(115, '回执状态', 'edu_receipt_status', '0', 'admin', sysdate(), '', null, '通知回执状态');
insert into sys_dict_type values(116, '档案类型', 'edu_archive_type', '0', 'admin', sysdate(), '', null, '教务处资料档案类型');
insert into sys_dict_type values(117, '档案来源', 'edu_archive_source', '0', 'admin', sysdate(), '', null, '教务处资料档案来源业务');
insert into sys_dict_type values(118, '归档状态', 'edu_archive_status', '0', 'admin', sysdate(), '', null, '教务处资料档案状态');
insert into sys_dict_type values(119, '宣传素材类型', 'edu_publicity_type', '0', 'admin', sysdate(), '', null, '教学宣传素材类型');
insert into sys_dict_type values(120, '宣传素材状态', 'edu_publicity_status', '0', 'admin', sysdate(), '', null, '教学宣传素材流转状态');
insert into sys_dict_type values(121, '教学运行问题分类', 'edu_operation_issue_type', '0', 'admin', sysdate(), '', null, '教学运行简化工单问题分类');
insert into sys_dict_type values(122, '教学运行工单状态', 'edu_operation_issue_status', '0', 'admin', sysdate(), '', null, '教学运行简化工单状态');

insert into sys_dict_data values(270, 1, '材料申报', '1', 'edu_archive_source', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '材料申报');
insert into sys_dict_data values(271, 2, '用印申请', '2', 'edu_archive_source', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '用印申请');
insert into sys_dict_data values(272, 3, '会议活动', '3', 'edu_archive_source', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '会议活动');
insert into sys_dict_data values(273, 4, '项目管理', '4', 'edu_archive_source', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '项目管理');
insert into sys_dict_data values(274, 5, '通知回执', '5', 'edu_archive_source', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '通知回执');
insert into sys_dict_data values(275, 6, '手工登记', '6', 'edu_archive_source', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '手工登记');
insert into sys_dict_data values(280, 1, '待整理', '0', 'edu_archive_status', '', 'warning', 'Y', '0', 'admin', sysdate(), '', null, '待整理');
insert into sys_dict_data values(281, 2, '已归档', '1', 'edu_archive_status', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '已归档');
insert into sys_dict_data values(282, 3, '需补充', '2', 'edu_archive_status', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '需补充');
insert into sys_dict_data values(283, 4, '已借阅', '3', 'edu_archive_status', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '已借阅');
insert into sys_dict_data values(260, 1, '申报材料', '1', 'edu_archive_type', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '申报材料');
insert into sys_dict_data values(261, 2, '会议资料', '2', 'edu_archive_type', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '会议资料');
insert into sys_dict_data values(262, 3, '用印材料', '3', 'edu_archive_type', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '用印材料');
insert into sys_dict_data values(263, 4, '项目成果', '4', 'edu_archive_type', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '项目成果');
insert into sys_dict_data values(264, 5, '通知附件', '5', 'edu_archive_type', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '通知附件');
insert into sys_dict_data values(265, 6, '其他', '6', 'edu_archive_type', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '其他档案');
insert into sys_dict_data values(140, 1, '待提交', '0', 'edu_audit_status', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '待提交');
insert into sys_dict_data values(141, 2, '待审核', '1', 'edu_audit_status', '', 'warning', 'Y', '0', 'admin', sysdate(), '', null, '待审核');
insert into sys_dict_data values(142, 3, '退回修改', '2', 'edu_audit_status', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '退回修改');
insert into sys_dict_data values(143, 4, '审核通过', '3', 'edu_audit_status', '', 'primary', 'N', '0', 'admin', sysdate(), '', null, '审核通过');
insert into sys_dict_data values(144, 5, '已归档', '4', 'edu_audit_status', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '已归档');
insert into sys_dict_data values(120, 1, '开放', '0', 'edu_batch_status', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '入口开放');
insert into sys_dict_data values(121, 2, '关闭', '1', 'edu_batch_status', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '入口关闭');
insert into sys_dict_data values(110, 1, '教改项目', '1', 'edu_material_type', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '教改项目材料');
insert into sys_dict_data values(111, 2, '教学成果奖', '2', 'edu_material_type', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '教学成果奖材料');
insert into sys_dict_data values(112, 3, '教材建设', '3', 'edu_material_type', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '教材建设材料');
insert into sys_dict_data values(113, 4, '课程建设', '4', 'edu_material_type', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '课程建设材料');
insert into sys_dict_data values(114, 5, '其他材料', '5', 'edu_material_type', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '其他材料');
insert into sys_dict_data values(180, 1, '筹备中', '0', 'edu_meeting_status', '', 'warning', 'Y', '0', 'admin', sysdate(), '', null, '筹备中');
insert into sys_dict_data values(181, 2, '已发布', '1', 'edu_meeting_status', '', 'primary', 'N', '0', 'admin', sysdate(), '', null, '已发布');
insert into sys_dict_data values(182, 3, '已完成', '2', 'edu_meeting_status', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '已完成');
insert into sys_dict_data values(183, 4, '已取消', '3', 'edu_meeting_status', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '已取消');
insert into sys_dict_data values(170, 1, '工作会议', '1', 'edu_meeting_type', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '工作会议');
insert into sys_dict_data values(171, 2, '评审会议', '2', 'edu_meeting_type', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '评审会议');
insert into sys_dict_data values(172, 3, '培训活动', '3', 'edu_meeting_type', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '培训活动');
insert into sys_dict_data values(173, 4, '宣传拍摄', '4', 'edu_meeting_type', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '宣传拍摄');
insert into sys_dict_data values(174, 5, '其他', '5', 'edu_meeting_type', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '其他活动');
insert into sys_dict_data values(230, 1, '草稿', '0', 'edu_notice_status', '', 'default', 'Y', '0', 'admin', sysdate(), '', null, '草稿');
insert into sys_dict_data values(231, 2, '已发布', '1', 'edu_notice_status', '', 'primary', 'N', '0', 'admin', sysdate(), '', null, '已发布');
insert into sys_dict_data values(232, 3, '已关闭', '2', 'edu_notice_status', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '已关闭');
insert into sys_dict_data values(220, 1, '材料通知', '1', 'edu_notice_type', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '材料申报相关通知');
insert into sys_dict_data values(221, 2, '会议通知', '2', 'edu_notice_type', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '会议活动相关通知');
insert into sys_dict_data values(222, 3, '工作提醒', '3', 'edu_notice_type', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '日常工作提醒');
insert into sys_dict_data values(223, 4, '统计报送', '4', 'edu_notice_type', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '统计数据报送');
insert into sys_dict_data values(224, 5, '其他', '5', 'edu_notice_type', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '其他通知');
insert into sys_dict_data values(320, 1, '待处理', '0', 'edu_operation_issue_status', '', 'default', 'Y', '0', 'admin', sysdate(), '', null, '待处理');
insert into sys_dict_data values(321, 2, '处理中', '1', 'edu_operation_issue_status', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '处理中');
insert into sys_dict_data values(322, 3, '待确认', '2', 'edu_operation_issue_status', '', 'primary', 'N', '0', 'admin', sysdate(), '', null, '待确认');
insert into sys_dict_data values(323, 4, '已关闭', '3', 'edu_operation_issue_status', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '已关闭');
insert into sys_dict_data values(310, 1, '教学安排', '1', 'edu_operation_issue_type', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '教学安排');
insert into sys_dict_data values(311, 2, '材料报送', '2', 'edu_operation_issue_type', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '材料报送');
insert into sys_dict_data values(312, 3, '系统使用', '3', 'edu_operation_issue_type', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '系统使用');
insert into sys_dict_data values(313, 4, '会议活动', '4', 'edu_operation_issue_type', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '会议活动');
insert into sys_dict_data values(314, 5, '用印咨询', '5', 'edu_operation_issue_type', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '用印咨询');
insert into sys_dict_data values(315, 6, '其他', '6', 'edu_operation_issue_type', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '其他');
insert into sys_dict_data values(100, 1, '学院', '1', 'edu_org_type', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '学院');
insert into sys_dict_data values(101, 2, '教学科研机构', '2', 'edu_org_type', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '教学科研机构');
insert into sys_dict_data values(102, 3, '附属机构', '3', 'edu_org_type', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '附属机构');
insert into sys_dict_data values(103, 4, '委员会', '4', 'edu_org_type', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '委员会');
insert into sys_dict_data values(130, 1, '未预审', '0', 'edu_precheck_status', '', 'default', 'Y', '0', 'admin', sysdate(), '', null, '未预审');
insert into sys_dict_data values(131, 2, '通过', '1', 'edu_precheck_status', '', 'primary', 'N', '0', 'admin', sysdate(), '', null, '预审通过');
insert into sys_dict_data values(132, 3, '异常', '2', 'edu_precheck_status', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '预审异常');
insert into sys_dict_data values(200, 1, '校级', '1', 'edu_project_level', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '校级');
insert into sys_dict_data values(201, 2, '省级', '2', 'edu_project_level', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '省级');
insert into sys_dict_data values(202, 3, '国家级', '3', 'edu_project_level', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '国家级');
insert into sys_dict_data values(203, 4, '其他', '4', 'edu_project_level', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '其他');
insert into sys_dict_data values(210, 1, '储备', '0', 'edu_project_status', '', 'default', 'Y', '0', 'admin', sysdate(), '', null, '储备');
insert into sys_dict_data values(211, 2, '已立项', '1', 'edu_project_status', '', 'primary', 'N', '0', 'admin', sysdate(), '', null, '已立项');
insert into sys_dict_data values(212, 3, '在研', '2', 'edu_project_status', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '在研');
insert into sys_dict_data values(213, 4, '中期检查', '3', 'edu_project_status', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '中期检查');
insert into sys_dict_data values(214, 5, '已结项', '4', 'edu_project_status', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '已结项');
insert into sys_dict_data values(215, 6, '终止', '5', 'edu_project_status', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '终止');
insert into sys_dict_data values(190, 1, '教改项目', '1', 'edu_project_type', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '教改项目');
insert into sys_dict_data values(191, 2, '课程建设', '2', 'edu_project_type', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '课程建设');
insert into sys_dict_data values(192, 3, '教材建设', '3', 'edu_project_type', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '教材建设');
insert into sys_dict_data values(193, 4, '教学成果奖', '4', 'edu_project_type', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '教学成果奖');
insert into sys_dict_data values(194, 5, '其他', '5', 'edu_project_type', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '其他项目');
insert into sys_dict_data values(300, 1, '采集中', '0', 'edu_publicity_status', '', 'default', 'Y', '0', 'admin', sysdate(), '', null, '采集中');
insert into sys_dict_data values(301, 2, '待审核', '1', 'edu_publicity_status', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '待审核');
insert into sys_dict_data values(302, 3, '已通过', '2', 'edu_publicity_status', '', 'primary', 'N', '0', 'admin', sysdate(), '', null, '已通过');
insert into sys_dict_data values(303, 4, '退回修改', '3', 'edu_publicity_status', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '退回修改');
insert into sys_dict_data values(304, 5, '已发布', '4', 'edu_publicity_status', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '已发布');
insert into sys_dict_data values(305, 6, '已归档', '5', 'edu_publicity_status', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '已归档');
insert into sys_dict_data values(290, 1, '图片', '1', 'edu_publicity_type', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '图片素材');
insert into sys_dict_data values(291, 2, '视频', '2', 'edu_publicity_type', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '视频素材');
insert into sys_dict_data values(292, 3, '文稿', '3', 'edu_publicity_type', '', 'warning', 'N', '0', 'admin', sysdate(), '', null, '文稿素材');
insert into sys_dict_data values(293, 4, '新闻稿', '4', 'edu_publicity_type', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '新闻稿素材');
insert into sys_dict_data values(294, 5, '海报', '5', 'edu_publicity_type', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '海报素材');
insert into sys_dict_data values(295, 6, '其他', '6', 'edu_publicity_type', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '其他素材');
insert into sys_dict_data values(240, 1, '未读', '0', 'edu_read_status', '', 'default', 'Y', '0', 'admin', sysdate(), '', null, '未读');
insert into sys_dict_data values(241, 2, '已读', '1', 'edu_read_status', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '已读');
insert into sys_dict_data values(250, 1, '待回执', '0', 'edu_receipt_status', '', 'warning', 'Y', '0', 'admin', sysdate(), '', null, '待回执');
insert into sys_dict_data values(251, 2, '已回执', '1', 'edu_receipt_status', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '已回执');
insert into sys_dict_data values(252, 3, '逾期', '2', 'edu_receipt_status', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '逾期');
insert into sys_dict_data values(253, 4, '无需回执', '3', 'edu_receipt_status', '', 'info', 'N', '0', 'admin', sysdate(), '', null, '无需回执');
insert into sys_dict_data values(160, 1, '草稿', '0', 'edu_seal_status', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '草稿');
insert into sys_dict_data values(161, 2, '待审核', '1', 'edu_seal_status', '', 'warning', 'Y', '0', 'admin', sysdate(), '', null, '待审核');
insert into sys_dict_data values(162, 3, '退回修改', '2', 'edu_seal_status', '', 'danger', 'N', '0', 'admin', sysdate(), '', null, '退回修改');
insert into sys_dict_data values(163, 4, '审核通过', '3', 'edu_seal_status', '', 'primary', 'N', '0', 'admin', sysdate(), '', null, '审核通过');
insert into sys_dict_data values(164, 5, '已领取/已办理', '4', 'edu_seal_status', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '已领取/已办理');
insert into sys_dict_data values(150, 1, '教务处公章', '1', 'edu_seal_type', '', 'primary', 'Y', '0', 'admin', sysdate(), '', null, '教务处公章');
insert into sys_dict_data values(151, 2, '教务处证明章', '2', 'edu_seal_type', '', 'success', 'N', '0', 'admin', sysdate(), '', null, '教务处证明章');
insert into sys_dict_data values(152, 3, '其他', '3', 'edu_seal_type', '', 'default', 'N', '0', 'admin', sysdate(), '', null, '其他用印');

-- 三、菜单与按钮权限

insert into sys_menu values(2000, '机构账号', 0, 6, '#', '', 'M', '0', '1', '', 'fa fa-university', 'admin', sysdate(), '', null, '教学科研机构和学院联系人账号');
insert into sys_menu values(2030, '材料申报', 2230, 1, '#', '', 'M', '0', '1', '', 'fa fa-upload', 'admin', sysdate(), '', null, '材料申报与归档管理');
insert into sys_menu values(2120, '通知回执', 2250, 2, '#', '', 'M', '0', '1', '', 'fa fa-check-square-o', 'admin', sysdate(), '', null, '通知确认与催办');
insert into sys_menu values(2230, '材料中心', 0, 2, '#', '', 'M', '0', '1', '', 'fa fa-folder-open', 'admin', sysdate(), '', null, '材料申报、文件清单和档案检索入口');
insert into sys_menu values(2240, '项目中心', 0, 3, '#', '', 'M', '0', '1', '', 'fa fa-tasks', 'admin', sysdate(), '', null, '教改项目、成果奖和建设类项目台账入口');
insert into sys_menu values(2250, '会议通知', 0, 5, '#', '', 'M', '0', '1', '', 'fa fa-bell-o', 'admin', sysdate(), '', null, '会议活动、通知任务和回执催办入口');
insert into sys_menu values(2001, '机构管理', 2000, 1, '/edu/org', '', 'C', '0', '1', 'edu:org:view', 'fa fa-sitemap', 'admin', sysdate(), '', null, '教学科研机构管理');
insert into sys_menu values(2002, '联系人账号', 2000, 2, '/edu/contact', '', 'C', '0', '1', 'edu:contact:view', 'fa fa-address-book-o', 'admin', sysdate(), '', null, '学院联系人及材料对接账号');
insert into sys_menu values(2031, '申报入口', 2030, 1, '/edu/material/batch', '', 'C', '0', '1', 'edu:materialBatch:view', 'fa fa-list-alt', 'admin', sysdate(), '', null, '材料申报入口管理');
insert into sys_menu values(2032, '提交记录', 2030, 2, '/edu/material/submission', '', 'C', '0', '1', 'edu:materialSubmission:view', 'fa fa-upload', 'admin', sysdate(), '', null, '材料提交、审核、退回与归档');
insert into sys_menu values(2060, '用印申请', 0, 4, '/edu/seal', '', 'C', '0', '1', 'edu:seal:view', 'fa fa-pencil-square', 'admin', sysdate(), '', null, '教务处用印申请');
insert into sys_menu values(2080, '会议活动', 2250, 1, '/edu/meeting', '', 'C', '0', '1', 'edu:meeting:view', 'fa fa-calendar-check-o', 'admin', sysdate(), '', null, '教务处会议活动');
insert into sys_menu values(2100, '项目管理', 2240, 1, '/edu/project', '', 'C', '0', '1', 'edu:project:view', 'fa fa-list-alt', 'admin', sysdate(), '', null, '教研项目生命周期管理');
insert into sys_menu values(2121, '通知任务', 2120, 1, '/edu/notice/task', '', 'C', '0', '1', 'edu:noticeTask:view', 'fa fa-send', 'admin', sysdate(), '', null, '通知任务发布与关闭');
insert into sys_menu values(2122, '回执记录', 2120, 2, '/edu/notice/receipt', '', 'C', '0', '1', 'edu:noticeReceipt:view', 'fa fa-check-square-o', 'admin', sysdate(), '', null, '通知阅读、回执与催办');
insert into sys_menu values(2160, '档案中心', 2230, 2, '/edu/archive', '', 'C', '0', '1', 'edu:archive:view', 'fa fa-archive', 'admin', sysdate(), '', null, '跨业务资料档案中心');
insert into sys_menu values(2180, '宣传素材', 2240, 9, '/edu/publicity', '', 'C', '1', '1', 'edu:publicity:view', 'fa fa-camera', 'admin', sysdate(), '', null, '教学改革宣传素材管理');
insert into sys_menu values(2200, '教学运行', 0, 90, '/edu/operation', '', 'C', '1', '1', 'edu:operation:view', 'fa fa-comments-o', 'admin', sysdate(), '', null, '教学运行简化工单');
insert into sys_menu values(2220, '工作台', 0, 1, '/system/main', '', 'C', '1', '1', '', 'fa fa-home', 'admin', sysdate(), '', null, '登录后的业务总览和待办入口');
insert into sys_menu values(2010, '机构查询', 2001, 1, '#', '', 'F', '0', '1', 'edu:org:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2011, '机构新增', 2001, 2, '#', '', 'F', '0', '1', 'edu:org:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2012, '机构修改', 2001, 3, '#', '', 'F', '0', '1', 'edu:org:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2013, '机构删除', 2001, 4, '#', '', 'F', '0', '1', 'edu:org:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2014, '机构导出', 2001, 5, '#', '', 'F', '0', '1', 'edu:org:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2020, '联系人查询', 2002, 1, '#', '', 'F', '0', '1', 'edu:contact:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2021, '联系人新增', 2002, 2, '#', '', 'F', '0', '1', 'edu:contact:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2022, '联系人修改', 2002, 3, '#', '', 'F', '0', '1', 'edu:contact:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2023, '联系人删除', 2002, 4, '#', '', 'F', '0', '1', 'edu:contact:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2024, '联系人导出', 2002, 5, '#', '', 'F', '0', '1', 'edu:contact:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2040, '申报入口查询', 2031, 1, '#', '', 'F', '0', '1', 'edu:materialBatch:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2041, '申报入口新增', 2031, 2, '#', '', 'F', '0', '1', 'edu:materialBatch:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2042, '申报入口修改', 2031, 3, '#', '', 'F', '0', '1', 'edu:materialBatch:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2043, '申报入口删除', 2031, 4, '#', '', 'F', '0', '1', 'edu:materialBatch:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2044, '申报入口导出', 2031, 5, '#', '', 'F', '0', '1', 'edu:materialBatch:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2050, '提交记录查询', 2032, 1, '#', '', 'F', '0', '1', 'edu:materialSubmission:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2051, '提交记录新增', 2032, 2, '#', '', 'F', '0', '1', 'edu:materialSubmission:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2052, '提交记录修改', 2032, 3, '#', '', 'F', '0', '1', 'edu:materialSubmission:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2053, '提交记录删除', 2032, 4, '#', '', 'F', '0', '1', 'edu:materialSubmission:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2054, '提交记录导出', 2032, 5, '#', '', 'F', '0', '1', 'edu:materialSubmission:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2055, '材料预审', 2032, 6, '#', '', 'F', '0', '1', 'edu:materialSubmission:precheck', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2056, '材料审核', 2032, 7, '#', '', 'F', '0', '1', 'edu:materialSubmission:audit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2057, '材料归档', 2032, 8, '#', '', 'F', '0', '1', 'edu:materialSubmission:archive', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2058, '材料文件', 2032, 9, '#', '', 'F', '0', '1', 'edu:materialFile:view', '#', 'admin', sysdate(), '', null, '材料附件窗口');
insert into sys_menu values(2059, '文件查询', 2032, 10, '#', '', 'F', '0', '1', 'edu:materialFile:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2061, '文件上传', 2032, 11, '#', '', 'F', '0', '1', 'edu:materialFile:upload', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2062, '文件替换', 2032, 12, '#', '', 'F', '0', '1', 'edu:materialFile:replace', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2063, '文件删除', 2032, 13, '#', '', 'F', '0', '1', 'edu:materialFile:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2070, '用印查询', 2060, 1, '#', '', 'F', '0', '1', 'edu:seal:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2071, '用印新增', 2060, 2, '#', '', 'F', '0', '1', 'edu:seal:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2072, '用印修改', 2060, 3, '#', '', 'F', '0', '1', 'edu:seal:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2073, '用印删除', 2060, 4, '#', '', 'F', '0', '1', 'edu:seal:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2074, '用印导出', 2060, 5, '#', '', 'F', '0', '1', 'edu:seal:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2075, '用印审核', 2060, 6, '#', '', 'F', '0', '1', 'edu:seal:audit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2076, '用印登记', 2060, 7, '#', '', 'F', '0', '1', 'edu:seal:register', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2090, '会议查询', 2080, 1, '#', '', 'F', '0', '1', 'edu:meeting:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2091, '会议新增', 2080, 2, '#', '', 'F', '0', '1', 'edu:meeting:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2092, '会议修改', 2080, 3, '#', '', 'F', '0', '1', 'edu:meeting:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2093, '会议删除', 2080, 4, '#', '', 'F', '0', '1', 'edu:meeting:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2094, '会议导出', 2080, 5, '#', '', 'F', '0', '1', 'edu:meeting:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2095, '会议状态', 2080, 6, '#', '', 'F', '0', '1', 'edu:meeting:status', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2110, '项目查询', 2100, 1, '#', '', 'F', '0', '1', 'edu:project:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2111, '项目新增', 2100, 2, '#', '', 'F', '0', '1', 'edu:project:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2112, '项目修改', 2100, 3, '#', '', 'F', '0', '1', 'edu:project:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2113, '项目删除', 2100, 4, '#', '', 'F', '0', '1', 'edu:project:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2114, '项目导出', 2100, 5, '#', '', 'F', '0', '1', 'edu:project:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2115, '项目状态', 2100, 6, '#', '', 'F', '0', '1', 'edu:project:status', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2116, '项目归档', 2100, 7, '#', '', 'F', '0', '1', 'edu:project:archive', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2130, '通知查询', 2121, 1, '#', '', 'F', '0', '1', 'edu:noticeTask:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2131, '通知新增', 2121, 2, '#', '', 'F', '0', '1', 'edu:noticeTask:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2132, '通知修改', 2121, 3, '#', '', 'F', '0', '1', 'edu:noticeTask:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2133, '通知删除', 2121, 4, '#', '', 'F', '0', '1', 'edu:noticeTask:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2134, '通知导出', 2121, 5, '#', '', 'F', '0', '1', 'edu:noticeTask:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2135, '通知发布', 2121, 6, '#', '', 'F', '0', '1', 'edu:noticeTask:publish', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2136, '通知关闭', 2121, 7, '#', '', 'F', '0', '1', 'edu:noticeTask:close', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2140, '回执查询', 2122, 1, '#', '', 'F', '0', '1', 'edu:noticeReceipt:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2141, '回执新增', 2122, 2, '#', '', 'F', '0', '1', 'edu:noticeReceipt:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2142, '回执修改', 2122, 3, '#', '', 'F', '0', '1', 'edu:noticeReceipt:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2143, '回执删除', 2122, 4, '#', '', 'F', '0', '1', 'edu:noticeReceipt:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2144, '回执导出', 2122, 5, '#', '', 'F', '0', '1', 'edu:noticeReceipt:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2145, '回执状态', 2122, 6, '#', '', 'F', '0', '1', 'edu:noticeReceipt:status', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2170, '档案查询', 2160, 1, '#', '', 'F', '0', '1', 'edu:archive:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2171, '档案新增', 2160, 2, '#', '', 'F', '0', '1', 'edu:archive:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2172, '档案修改', 2160, 3, '#', '', 'F', '0', '1', 'edu:archive:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2173, '档案删除', 2160, 4, '#', '', 'F', '0', '1', 'edu:archive:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2174, '档案导出', 2160, 5, '#', '', 'F', '0', '1', 'edu:archive:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2175, '档案状态', 2160, 6, '#', '', 'F', '0', '1', 'edu:archive:status', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2190, '素材查询', 2180, 1, '#', '', 'F', '1', '1', 'edu:publicity:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2191, '素材新增', 2180, 2, '#', '', 'F', '1', '1', 'edu:publicity:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2192, '素材修改', 2180, 3, '#', '', 'F', '1', '1', 'edu:publicity:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2193, '素材删除', 2180, 4, '#', '', 'F', '1', '1', 'edu:publicity:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2194, '素材导出', 2180, 5, '#', '', 'F', '1', '1', 'edu:publicity:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2195, '素材状态', 2180, 6, '#', '', 'F', '1', '1', 'edu:publicity:status', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2210, '工单查询', 2200, 1, '#', '', 'F', '1', '1', 'edu:operation:list', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2211, '工单新增', 2200, 2, '#', '', 'F', '1', '1', 'edu:operation:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2212, '工单修改', 2200, 3, '#', '', 'F', '1', '1', 'edu:operation:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2213, '工单删除', 2200, 4, '#', '', 'F', '1', '1', 'edu:operation:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2214, '工单导出', 2200, 5, '#', '', 'F', '1', '1', 'edu:operation:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values(2215, '工单状态', 2200, 6, '#', '', 'F', '1', '1', 'edu:operation:status', '#', 'admin', sysdate(), '', null, '');

-- 业务菜单排在前面，系统菜单排在后面
update sys_menu set order_num = 7  where menu_id = 1;
update sys_menu set order_num = 98 where menu_id = 2;
update sys_menu set order_num = 99 where menu_id = 3;

-- 四、业务角色
insert into sys_role values(100, '教务业务专员',   'edu_staff',    10, '1', '0', '0', 'admin', sysdate(), '', null, '创建申报入口，审核、退回和归档材料');
insert into sys_role values(101, '学院业务联络员', 'college_link', 11, '5', '0', '0', 'admin', sysdate(), '', null, '提交本学院材料，查看退回意见并补交');
insert into sys_role values(102, '用印管理员',     'seal_manager', 12, '1', '0', '0', 'admin', sysdate(), '', null, '审核用印申请，登记办理结果');

insert into sys_role_menu (role_id, menu_id)
select 100, menu_id from sys_menu where menu_id in (
  2000, 2001, 2002, 2010, 2011, 2012, 2014, 2020, 2021, 2022, 2024, 2030, 2031, 2032, 2040,
  2041, 2042, 2044, 2050, 2051, 2052, 2054, 2055, 2056, 2057, 2058, 2059, 2060, 2061, 2062,
  2063, 2070, 2071, 2072, 2074, 2075, 2076, 2080, 2090, 2091, 2092, 2094, 2095, 2100, 2110,
  2111, 2112, 2114, 2115, 2116, 2120, 2121, 2122, 2130, 2131, 2132, 2134, 2135, 2136, 2140,
  2141, 2142, 2144, 2145, 2160, 2170, 2171, 2172, 2174, 2175, 2220, 2230, 2240, 2250
);

insert into sys_role_menu (role_id, menu_id)
select 101, menu_id from sys_menu where menu_id in (
  2030, 2031, 2032, 2040, 2050, 2051, 2052, 2058, 2059, 2060, 2061, 2062, 2063, 2070, 2071,
  2072, 2120, 2121, 2122, 2130, 2140, 2145, 2220, 2230, 2250
);

insert into sys_role_menu (role_id, menu_id)
select 102, menu_id from sys_menu where menu_id in (
  2060, 2070, 2071, 2072, 2074, 2075, 2076
);
