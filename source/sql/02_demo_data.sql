-- 教务协同管理系统演示版：虚构演示数据
-- 使用方法：在 01_schema.sql 之后执行。
-- 学校、学院、账号、材料和编号全部虚构，时间按执行当天往前推算。
-- 演示账号默认停用且没有密码。请用 RuoYi 自带的管理员登录，在用户管理里重置密码并启用。

set names utf8mb4;

-- 一、部门与账号
insert into sys_dept values(200, 100, '0,100', '示例大学教务处', 10, '', '', '', '0', '0', 'admin', sysdate(), '', null);
insert into sys_dept values(201, 100, '0,100', '示例大学各学院', 11, '', '', '', '0', '0', 'admin', sysdate(), '', null);

insert into sys_user values(100, 200, 'office01',  '教务审核人',         '00', '', '', '2', '', '', '', '1', '0', '', null, null, 'admin', sysdate(), '', null, '演示账号');
insert into sys_user values(101, 200, 'seal01',    '用印办理人',         '00', '', '', '2', '', '', '', '1', '0', '', null, null, 'admin', sysdate(), '', null, '演示账号');
insert into sys_user values(110, 201, 'college01', '艺术设计学院联络人', '00', '', '', '2', '', '', '', '1', '0', '', null, null, 'admin', sysdate(), '', null, '演示账号');
insert into sys_user values(111, 201, 'college02', '智能制造学院联络人', '00', '', '', '2', '', '', '', '1', '0', '', null, null, 'admin', sysdate(), '', null, '演示账号');
insert into sys_user values(112, 201, 'college03', '数字商务学院联络人', '00', '', '', '2', '', '', '', '1', '0', '', null, null, 'admin', sysdate(), '', null, '演示账号');
insert into sys_user values(113, 201, 'college04', '城市规划学院联络人', '00', '', '', '2', '', '', '', '1', '0', '', null, null, 'admin', sysdate(), '', null, '演示账号');
insert into sys_user values(114, 201, 'college05', '护理学院联络人', '00', '', '', '2', '', '', '', '1', '0', '', null, null, 'admin', sysdate(), '', null, '演示账号');
insert into sys_user values(115, 201, 'college06', '环境科学学院联络人', '00', '', '', '2', '', '', '', '1', '0', '', null, null, 'admin', sysdate(), '', null, '演示账号');
insert into sys_user values(116, 201, 'college07', '旅游管理学院联络人', '00', '', '', '2', '', '', '', '1', '0', '', null, null, 'admin', sysdate(), '', null, '演示账号');
insert into sys_user values(117, 201, 'college08', '食品工程学院联络人', '00', '', '', '2', '', '', '', '1', '0', '', null, null, 'admin', sysdate(), '', null, '演示账号');

insert into sys_user_role values(100, 100);
insert into sys_user_role values(101, 102);
insert into sys_user_role values(110, 101);
insert into sys_user_role values(111, 101);
insert into sys_user_role values(112, 101);
insert into sys_user_role values(113, 101);
insert into sys_user_role values(114, 101);
insert into sys_user_role values(115, 101);
insert into sys_user_role values(116, 101);
insert into sys_user_role values(117, 101);

-- 二、学院与联络人
insert into edu_org values(100, '艺术设计学院', '艺术设计', '1', '艺术设计学院联络人', '', '', 1, '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org values(101, '智能制造学院', '智能制造', '1', '智能制造学院联络人', '', '', 2, '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org values(102, '数字商务学院', '数字商务', '1', '数字商务学院联络人', '', '', 3, '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org values(103, '城市规划学院', '城市规划', '1', '城市规划学院联络人', '', '', 4, '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org values(104, '护理学院', '护理', '1', '护理学院联络人', '', '', 5, '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org values(105, '环境科学学院', '环境科学', '1', '环境科学学院联络人', '', '', 6, '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org values(106, '旅游管理学院', '旅游管理', '1', '旅游管理学院联络人', '', '', 7, '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org values(107, '食品工程学院', '食品工程', '1', '食品工程学院联络人', '', '', 8, '0', 'admin', sysdate(), '', null, '虚构数据');

insert into edu_org_contact values(100, 100, '艺术设计学院联络人', '学院业务联络员', '', '', 'Y', 'college01', '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org_contact values(101, 101, '智能制造学院联络人', '学院业务联络员', '', '', 'Y', 'college02', '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org_contact values(102, 102, '数字商务学院联络人', '学院业务联络员', '', '', 'Y', 'college03', '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org_contact values(103, 103, '城市规划学院联络人', '学院业务联络员', '', '', 'Y', 'college04', '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org_contact values(104, 104, '护理学院联络人', '学院业务联络员', '', '', 'Y', 'college05', '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org_contact values(105, 105, '环境科学学院联络人', '学院业务联络员', '', '', 'Y', 'college06', '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org_contact values(106, 106, '旅游管理学院联络人', '学院业务联络员', '', '', 'Y', 'college07', '0', 'admin', sysdate(), '', null, '虚构数据');
insert into edu_org_contact values(107, 107, '食品工程学院联络人', '学院业务联络员', '', '', 'Y', 'college08', '0', 'admin', sysdate(), '', null, '虚构数据');

-- 三、申报入口
insert into edu_material_batch values(100, '校级教学改革项目申报材料', '1', date_sub(sysdate(), interval 16 day), date_add(sysdate(), interval 2 day), '1. 项目申报书；2. 学院汇总表；3. 学院推荐意见，需加盖学院公章；4. 支撑材料，选交。', '', '必交三项齐全；申报书和推荐意见为 PDF，汇总表为 Excel。', '0', 'admin', date_sub(sysdate(), interval 16 day), '', null, '虚构数据');
insert into edu_material_batch values(101, '实验教学示范课申报材料', '4', date_sub(sysdate(), interval 36 day), date_sub(sysdate(), interval 18 day), '1. 示范课申请表；2. 实验教学大纲。', '', '两项均为 PDF，申请表需学院负责人签字。', '1', 'admin', date_sub(sysdate(), interval 36 day), '', null, '虚构数据');

-- 四、提交记录，覆盖待审核、退回修改、审核通过和已归档四种状态
insert into edu_material_submission values(101, 100, 101, '智能制造学院联络人', '', 4, '示例登记，没有实际文件', date_sub(sysdate(), interval 2 day), '0', '', '1', '', '', 'college02', date_sub(sysdate(), interval 2 day), '', null, '虚构数据');
insert into edu_material_submission values(102, 100, 102, '数字商务学院联络人', '', 3, '示例登记，没有实际文件', date_sub(sysdate(), interval 3 day), '1', '预审通过：已登记材料文件，提交机构、申报入口和文件数量等基础信息完整。', '1', '', '', 'college03', date_sub(sysdate(), interval 3 day), '', null, '虚构数据');
insert into edu_material_submission values(103, 100, 103, '城市规划学院联络人', '', 4, '示例登记，没有实际文件', date_sub(sysdate(), interval 6 day), '1', '预审通过：已登记材料文件，提交机构、申报入口和文件数量等基础信息完整。', '3', '', '', 'college04', date_sub(sysdate(), interval 6 day), '', null, '虚构数据');
insert into edu_material_submission values(104, 100, 104, '护理学院联络人', '', 3, '示例登记，没有实际文件', date_sub(sysdate(), interval 9 day), '1', '预审通过：已登记材料文件，提交机构、申报入口和文件数量等基础信息完整。', '4', '', 'JG-DEMO-001', 'college05', date_sub(sysdate(), interval 9 day), '', null, '虚构数据');
insert into edu_material_submission values(105, 100, 105, '环境科学学院联络人', '', 3, '示例登记，没有实际文件', date_sub(sysdate(), interval 4 day), '2', '预审异常：需按退回原因补正后重新提交。', '2', '申报书页眉仍有“讨论稿”字样，请换成定稿。', '', 'college06', date_sub(sysdate(), interval 4 day), '', null, '虚构数据');
insert into edu_material_submission values(106, 101, 100, '艺术设计学院联络人', '', 2, '示例登记，没有实际文件', date_sub(sysdate(), interval 27 day), '1', '预审通过：已登记材料文件，提交机构、申报入口和文件数量等基础信息完整。', '4', '', 'SF-DEMO-001', 'college01', date_sub(sysdate(), interval 27 day), '', null, '虚构数据');
insert into edu_material_submission values(107, 101, 101, '智能制造学院联络人', '', 2, '示例登记，没有实际文件', date_sub(sysdate(), interval 26 day), '1', '预审通过：已登记材料文件，提交机构、申报入口和文件数量等基础信息完整。', '4', '', 'SF-DEMO-002', 'college02', date_sub(sysdate(), interval 26 day), '', null, '虚构数据');
insert into edu_material_submission values(108, 101, 103, '城市规划学院联络人', '', 2, '示例登记，没有实际文件', date_sub(sysdate(), interval 25 day), '1', '预审通过：已登记材料文件，提交机构、申报入口和文件数量等基础信息完整。', '4', '', 'SF-DEMO-003', 'college04', date_sub(sysdate(), interval 25 day), '', null, '虚构数据');
insert into edu_material_submission values(109, 101, 104, '护理学院联络人', '', 2, '示例登记，没有实际文件', date_sub(sysdate(), interval 24 day), '1', '预审通过：已登记材料文件，提交机构、申报入口和文件数量等基础信息完整。', '4', '', 'SF-DEMO-004', 'college05', date_sub(sysdate(), interval 24 day), '', null, '虚构数据');
insert into edu_material_submission values(110, 101, 105, '环境科学学院联络人', '', 2, '示例登记，没有实际文件', date_sub(sysdate(), interval 23 day), '1', '预审通过：已登记材料文件，提交机构、申报入口和文件数量等基础信息完整。', '4', '', 'SF-DEMO-005', 'college06', date_sub(sysdate(), interval 23 day), '', null, '虚构数据');

insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(100, 100, 101, '智能制造学院_项目申报书.pdf', '', 2202009, 'pdf', 'college02', date_sub(sysdate(), interval 2 day), '3', 'college02', date_sub(sysdate(), interval 2 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(101, 100, 101, '智能制造学院_汇总表.xlsx', '', 22528, 'xlsx', 'college02', date_sub(sysdate(), interval 2 day), '3', 'college02', date_sub(sysdate(), interval 2 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(102, 100, 101, '智能制造学院_推荐意见.pdf', '', 430080, 'pdf', 'college02', date_sub(sysdate(), interval 2 day), '3', 'college02', date_sub(sysdate(), interval 2 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(103, 100, 101, '智能制造学院_支撑材料.zip', '', 12897484, 'zip', 'college02', date_sub(sysdate(), interval 2 day), '3', 'college02', date_sub(sysdate(), interval 2 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(104, 100, 102, '数字商务学院_项目申报书.pdf', '', 2202009, 'pdf', 'college03', date_sub(sysdate(), interval 3 day), '3', 'college03', date_sub(sysdate(), interval 3 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(105, 100, 102, '数字商务学院_汇总表.xlsx', '', 22528, 'xlsx', 'college03', date_sub(sysdate(), interval 3 day), '3', 'college03', date_sub(sysdate(), interval 3 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(106, 100, 102, '数字商务学院_推荐意见.pdf', '', 430080, 'pdf', 'college03', date_sub(sysdate(), interval 3 day), '3', 'college03', date_sub(sysdate(), interval 3 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(107, 100, 103, '城市规划学院_项目申报书.pdf', '', 2202009, 'pdf', 'college04', date_sub(sysdate(), interval 6 day), '3', 'college04', date_sub(sysdate(), interval 6 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(108, 100, 103, '城市规划学院_汇总表.xlsx', '', 22528, 'xlsx', 'college04', date_sub(sysdate(), interval 6 day), '3', 'college04', date_sub(sysdate(), interval 6 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(109, 100, 103, '城市规划学院_推荐意见.pdf', '', 430080, 'pdf', 'college04', date_sub(sysdate(), interval 6 day), '3', 'college04', date_sub(sysdate(), interval 6 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(110, 100, 103, '城市规划学院_支撑材料.zip', '', 12897484, 'zip', 'college04', date_sub(sysdate(), interval 6 day), '3', 'college04', date_sub(sysdate(), interval 6 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(111, 100, 104, '护理学院_项目申报书.pdf', '', 2202009, 'pdf', 'college05', date_sub(sysdate(), interval 9 day), '3', 'college05', date_sub(sysdate(), interval 9 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(112, 100, 104, '护理学院_汇总表.xlsx', '', 22528, 'xlsx', 'college05', date_sub(sysdate(), interval 9 day), '3', 'college05', date_sub(sysdate(), interval 9 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(113, 100, 104, '护理学院_推荐意见.pdf', '', 430080, 'pdf', 'college05', date_sub(sysdate(), interval 9 day), '3', 'college05', date_sub(sysdate(), interval 9 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(114, 100, 105, '环境科学学院_项目申报书.pdf', '', 2202009, 'pdf', 'college06', date_sub(sysdate(), interval 4 day), '3', 'college06', date_sub(sysdate(), interval 4 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(115, 100, 105, '环境科学学院_汇总表.xlsx', '', 22528, 'xlsx', 'college06', date_sub(sysdate(), interval 4 day), '3', 'college06', date_sub(sysdate(), interval 4 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(116, 100, 105, '环境科学学院_推荐意见.pdf', '', 430080, 'pdf', 'college06', date_sub(sysdate(), interval 4 day), '3', 'college06', date_sub(sysdate(), interval 4 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(117, 101, 106, '艺术设计学院_示范课申请表.pdf', '', 655360, 'pdf', 'college01', date_sub(sysdate(), interval 27 day), '3', 'college01', date_sub(sysdate(), interval 27 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(118, 101, 106, '艺术设计学院_实验教学大纲.pdf', '', 1258291, 'pdf', 'college01', date_sub(sysdate(), interval 27 day), '3', 'college01', date_sub(sysdate(), interval 27 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(119, 101, 107, '智能制造学院_示范课申请表.pdf', '', 655360, 'pdf', 'college02', date_sub(sysdate(), interval 26 day), '3', 'college02', date_sub(sysdate(), interval 26 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(120, 101, 107, '智能制造学院_实验教学大纲.pdf', '', 1258291, 'pdf', 'college02', date_sub(sysdate(), interval 26 day), '3', 'college02', date_sub(sysdate(), interval 26 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(121, 101, 108, '城市规划学院_示范课申请表.pdf', '', 655360, 'pdf', 'college04', date_sub(sysdate(), interval 25 day), '3', 'college04', date_sub(sysdate(), interval 25 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(122, 101, 108, '城市规划学院_实验教学大纲.pdf', '', 1258291, 'pdf', 'college04', date_sub(sysdate(), interval 25 day), '3', 'college04', date_sub(sysdate(), interval 25 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(123, 101, 109, '护理学院_示范课申请表.pdf', '', 655360, 'pdf', 'college05', date_sub(sysdate(), interval 24 day), '3', 'college05', date_sub(sysdate(), interval 24 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(124, 101, 109, '护理学院_实验教学大纲.pdf', '', 1258291, 'pdf', 'college05', date_sub(sysdate(), interval 24 day), '3', 'college05', date_sub(sysdate(), interval 24 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(125, 101, 110, '环境科学学院_示范课申请表.pdf', '', 655360, 'pdf', 'college06', date_sub(sysdate(), interval 23 day), '3', 'college06', date_sub(sysdate(), interval 23 day), '虚构数据');
insert into edu_material_file (file_id, batch_id, submission_id, original_name, file_path, file_size, file_type, upload_by, upload_time, status, create_by, create_time, remark) values(126, 101, 110, '环境科学学院_实验教学大纲.pdf', '', 1258291, 'pdf', 'college06', date_sub(sysdate(), interval 23 day), '3', 'college06', date_sub(sysdate(), interval 23 day), '虚构数据');

-- 五、用印申请
insert into edu_seal_apply (apply_id, apply_title, org_id, applicant, seal_type, use_reason, receive_unit, handle_item, material_name, copies, purpose_desc, apply_time, audit_status, create_by, create_time, remark)
values(100, '教学改革项目推荐材料用印申请', 103, '城市规划学院联络人', '1', '推荐材料需要加盖公章', '有关单位', '提交项目推荐材料', '项目推荐材料', 1, '用于项目推荐', date_sub(sysdate(), interval 2 day), '1', 'college04', date_sub(sysdate(), interval 2 day), '虚构数据');
insert into edu_seal_apply (apply_id, apply_title, org_id, applicant, seal_type, use_reason, receive_unit, handle_item, material_name, copies, purpose_desc, apply_time, audit_status, audit_by, audit_time, return_reason, create_by, create_time, remark)
values(101, '课程建设证明用印申请', 101, '智能制造学院联络人', '2', '课程建设证明需要盖章', '有关单位', '开具课程建设证明', '课程建设证明', 2, '用于课程建设材料', date_sub(sysdate(), interval 6 day), '2', 'seal01', date_sub(sysdate(), interval 5 day), '份数与申请事由不一致，请核对后重新提交。', 'college02', date_sub(sysdate(), interval 6 day), '虚构数据');

-- 六、会议与通知
insert into edu_meeting values(100, '教学改革项目申报评审会', '2', date_add(sysdate(), interval 9 day), date_add(sysdate(), interval 9 day), '示例会议室', '教务处', '教务审核人', '各学院联络人、评审专家', '1. 评审表；2. 签到表；3. 会议通知。', '', '', '汇总评审意见并反馈各学院', '0', 'office01', sysdate(), '', null, '虚构数据');
insert into edu_notice_task values(100, '关于提交校级教学改革项目申报材料的通知', '1', date_sub(sysdate(), interval 16 day), date_add(sysdate(), interval 2 day), '请各学院按材料清单在截止日期前提交。', '', '1', 'office01', date_sub(sysdate(), interval 16 day), '', null, '虚构数据');
insert into edu_notice_receipt values(100, 100, 100, '艺术设计学院联络人', '1', date_sub(sysdate(), interval 15 day), '0', null, '', 0, null, 'office01', date_sub(sysdate(), interval 16 day), '', null, '虚构数据');
insert into edu_notice_receipt values(101, 100, 101, '智能制造学院联络人', '1', date_sub(sysdate(), interval 15 day), '1', date_sub(sysdate(), interval 15 day), '已收到', 0, null, 'office01', date_sub(sysdate(), interval 16 day), '', null, '虚构数据');
insert into edu_notice_receipt values(102, 100, 102, '数字商务学院联络人', '1', date_sub(sysdate(), interval 15 day), '1', date_sub(sysdate(), interval 15 day), '已收到', 0, null, 'office01', date_sub(sysdate(), interval 16 day), '', null, '虚构数据');
insert into edu_notice_receipt values(103, 100, 103, '城市规划学院联络人', '1', date_sub(sysdate(), interval 15 day), '1', date_sub(sysdate(), interval 15 day), '已收到', 0, null, 'office01', date_sub(sysdate(), interval 16 day), '', null, '虚构数据');
insert into edu_notice_receipt values(104, 100, 104, '护理学院联络人', '1', date_sub(sysdate(), interval 15 day), '1', date_sub(sysdate(), interval 15 day), '已收到', 0, null, 'office01', date_sub(sysdate(), interval 16 day), '', null, '虚构数据');
insert into edu_notice_receipt values(105, 100, 105, '环境科学学院联络人', '1', date_sub(sysdate(), interval 15 day), '1', date_sub(sysdate(), interval 15 day), '已收到', 0, null, 'office01', date_sub(sysdate(), interval 16 day), '', null, '虚构数据');
insert into edu_notice_receipt values(106, 100, 106, '旅游管理学院联络人', '0', null, '0', null, '', 0, null, 'office01', date_sub(sysdate(), interval 16 day), '', null, '虚构数据');
insert into edu_notice_receipt values(107, 100, 107, '食品工程学院联络人', '0', null, '0', null, '', 1, date_sub(sysdate(), interval 2 day), 'office01', date_sub(sysdate(), interval 16 day), '', null, '虚构数据');

-- 七、项目与档案
insert into edu_project values(100, '示例项目甲：实践教学改革', '1', '1', 104, '项目负责人甲', '', '2026', date_sub(sysdate(), interval 200 day), date_add(sysdate(), interval 400 day), 100, '2', '已完成课程调研，正在编写实践指导材料。', '', 'office01', sysdate(), '', null, '虚构数据');
insert into edu_project values(101, '示例项目乙：实验课程建设', '2', '1', 101, '项目负责人乙', '', '2026', date_sub(sysdate(), interval 300 day), date_add(sysdate(), interval 60 day), 101, '3', '实验大纲已修订，进入中期检查。', '', 'office01', sysdate(), '', null, '虚构数据');
insert into edu_archive values(100, '护理学院校级教学改革项目申报材料', '1', '1', 104, 104, '2026', 'JG-DEMO-001', '', '示例档案柜 A-01', date_sub(sysdate(), interval 7 day), '1', '教学改革,申报材料', 'office01', sysdate(), '', null, '虚构数据');
insert into edu_archive values(101, '艺术设计学院实验教学示范课申报材料', '1', '1', 106, 100, '2026', 'SF-DEMO-001', '', '示例档案柜 A-02', date_sub(sysdate(), interval 17 day), '1', '示范课,申报材料', 'office01', sysdate(), '', null, '虚构数据');

-- 八、宣传素材与教学运行，菜单默认隐藏
insert into edu_publicity_material values(100, '实践教学改革项目介绍文稿', '3', 104, 100, date_sub(sysdate(), interval 20 day), '教务审核人', '', '', '', null, '1', '', '教学改革', 'office01', sysdate(), '', null, '虚构数据');
insert into edu_operation_issue values(100, '申报材料命名方式咨询', '2', 105, '环境科学学院联络人', '', '教务审核人', date_sub(sysdate(), interval 4 day), date_sub(sysdate(), interval 3 day), '不确定汇总表的文件命名方式。', '按“学院名称_材料名称”命名。', date_sub(sysdate(), interval 3 day), '3', 'office01', sysdate(), '', null, '虚构数据');

-- 九、办理记录
insert into edu_business_log values(100, 'MATERIAL_SUBMISSION', 101, '材料提交', 'college02', date_sub(sysdate(), interval 2 day), '提交 4 份材料。', '虚构数据');
insert into edu_business_log values(101, 'MATERIAL_SUBMISSION', 102, '材料提交', 'college03', date_sub(sysdate(), interval 3 day), '提交 3 份材料。', '虚构数据');
insert into edu_business_log values(102, 'MATERIAL_SUBMISSION', 103, '材料提交', 'college04', date_sub(sysdate(), interval 6 day), '提交 4 份材料。', '虚构数据');
insert into edu_business_log values(103, 'MATERIAL_SUBMISSION', 103, '审核通过', 'office01', date_sub(sysdate(), interval 1 day), '材料提交记录已通过人工审核。', '虚构数据');
insert into edu_business_log values(104, 'MATERIAL_SUBMISSION', 104, '材料提交', 'college05', date_sub(sysdate(), interval 9 day), '提交 3 份材料。', '虚构数据');
insert into edu_business_log values(105, 'MATERIAL_SUBMISSION', 104, '审核通过', 'office01', date_sub(sysdate(), interval 4 day), '材料提交记录已通过人工审核。', '虚构数据');
insert into edu_business_log values(106, 'MATERIAL_SUBMISSION', 104, '归档', 'office01', date_sub(sysdate(), interval 3 day), '材料已归档，归档编号：JG-DEMO-001', '虚构数据');
insert into edu_business_log values(107, 'MATERIAL_SUBMISSION', 105, '材料提交', 'college06', date_sub(sysdate(), interval 4 day), '提交 3 份材料。', '虚构数据');
insert into edu_business_log values(108, 'MATERIAL_SUBMISSION', 105, '退回修改', 'office01', date_sub(sysdate(), interval 1 day), '申报书页眉仍有“讨论稿”字样，请换成定稿。', '虚构数据');
insert into edu_business_log values(109, 'MATERIAL_SUBMISSION', 106, '材料提交', 'college01', date_sub(sysdate(), interval 27 day), '提交 2 份材料。', '虚构数据');
insert into edu_business_log values(110, 'MATERIAL_SUBMISSION', 106, '审核通过', 'office01', date_sub(sysdate(), interval 22 day), '材料提交记录已通过人工审核。', '虚构数据');
insert into edu_business_log values(111, 'MATERIAL_SUBMISSION', 106, '归档', 'office01', date_sub(sysdate(), interval 21 day), '材料已归档，归档编号：SF-DEMO-001', '虚构数据');
insert into edu_business_log values(112, 'MATERIAL_SUBMISSION', 107, '材料提交', 'college02', date_sub(sysdate(), interval 26 day), '提交 2 份材料。', '虚构数据');
insert into edu_business_log values(113, 'MATERIAL_SUBMISSION', 107, '审核通过', 'office01', date_sub(sysdate(), interval 21 day), '材料提交记录已通过人工审核。', '虚构数据');
insert into edu_business_log values(114, 'MATERIAL_SUBMISSION', 107, '归档', 'office01', date_sub(sysdate(), interval 20 day), '材料已归档，归档编号：SF-DEMO-002', '虚构数据');
insert into edu_business_log values(115, 'MATERIAL_SUBMISSION', 108, '材料提交', 'college04', date_sub(sysdate(), interval 25 day), '提交 2 份材料。', '虚构数据');
insert into edu_business_log values(116, 'MATERIAL_SUBMISSION', 108, '审核通过', 'office01', date_sub(sysdate(), interval 20 day), '材料提交记录已通过人工审核。', '虚构数据');
insert into edu_business_log values(117, 'MATERIAL_SUBMISSION', 108, '归档', 'office01', date_sub(sysdate(), interval 19 day), '材料已归档，归档编号：SF-DEMO-003', '虚构数据');
insert into edu_business_log values(118, 'MATERIAL_SUBMISSION', 109, '材料提交', 'college05', date_sub(sysdate(), interval 24 day), '提交 2 份材料。', '虚构数据');
insert into edu_business_log values(119, 'MATERIAL_SUBMISSION', 109, '审核通过', 'office01', date_sub(sysdate(), interval 19 day), '材料提交记录已通过人工审核。', '虚构数据');
insert into edu_business_log values(120, 'MATERIAL_SUBMISSION', 109, '归档', 'office01', date_sub(sysdate(), interval 18 day), '材料已归档，归档编号：SF-DEMO-004', '虚构数据');
insert into edu_business_log values(121, 'MATERIAL_SUBMISSION', 110, '材料提交', 'college06', date_sub(sysdate(), interval 23 day), '提交 2 份材料。', '虚构数据');
insert into edu_business_log values(122, 'MATERIAL_SUBMISSION', 110, '审核通过', 'office01', date_sub(sysdate(), interval 18 day), '材料提交记录已通过人工审核。', '虚构数据');
insert into edu_business_log values(123, 'MATERIAL_SUBMISSION', 110, '归档', 'office01', date_sub(sysdate(), interval 17 day), '材料已归档，归档编号：SF-DEMO-005', '虚构数据');
