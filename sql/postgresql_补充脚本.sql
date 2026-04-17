-- ========================================
-- PostgreSQL补充脚本 - 添加注释、索引和序列设置
-- 在执行主SQL文件后运行此脚本
-- ========================================

-- 设置序列起始值
ALTER SEQUENCE sys_dept_dept_id_seq RESTART WITH 200;
ALTER SEQUENCE sys_user_user_id_seq RESTART WITH 100;
ALTER SEQUENCE sys_role_role_id_seq RESTART WITH 100;
ALTER SEQUENCE sys_menu_menu_id_seq RESTART WITH 2000;
ALTER SEQUENCE sys_oper_log_oper_id_seq RESTART WITH 100;
ALTER SEQUENCE sys_dict_type_dict_id_seq RESTART WITH 100;
ALTER SEQUENCE sys_dict_data_dict_code_seq RESTART WITH 100;
ALTER SEQUENCE sys_config_config_id_seq RESTART WITH 100;
ALTER SEQUENCE sys_logininfor_info_id_seq RESTART WITH 100;
ALTER SEQUENCE sys_job_job_id_seq RESTART WITH 100;
ALTER SEQUENCE sys_notice_notice_id_seq RESTART WITH 10;
ALTER SEQUENCE gen_table_table_id_seq RESTART WITH 1;
ALTER SEQUENCE gen_table_column_column_id_seq RESTART WITH 1;

-- 添加表注释
COMMENT ON TABLE sys_dept IS '部门表';
COMMENT ON TABLE sys_user IS '用户信息表';
COMMENT ON TABLE sys_post IS '岗位信息表';
COMMENT ON TABLE sys_role IS '角色信息表';
COMMENT ON TABLE sys_menu IS '菜单权限表';
COMMENT ON TABLE sys_user_role IS '用户和角色关联表';
COMMENT ON TABLE sys_role_menu IS '角色和菜单关联表';
COMMENT ON TABLE sys_role_dept IS '角色和部门关联表';
COMMENT ON TABLE sys_user_post IS '用户与岗位关联表';
COMMENT ON TABLE sys_oper_log IS '操作日志记录';
COMMENT ON TABLE sys_dict_type IS '字典类型表';
COMMENT ON TABLE sys_dict_data IS '字典数据表';
COMMENT ON TABLE sys_config IS '参数配置表';
COMMENT ON TABLE sys_logininfor IS '系统访问记录';
COMMENT ON TABLE sys_job IS '定时任务调度表';
COMMENT ON TABLE sys_job_log IS '定时任务调度日志表';
COMMENT ON TABLE sys_notice IS '通知公告表';
COMMENT ON TABLE gen_table IS '代码生成业务表';
COMMENT ON TABLE gen_table_column IS '代码生成业务表字段';

-- 添加字段注释 - sys_dept
COMMENT ON COLUMN sys_dept.dept_id IS '部门id';
COMMENT ON COLUMN sys_dept.parent_id IS '父部门id';
COMMENT ON COLUMN sys_dept.ancestors IS '祖级列表';
COMMENT ON COLUMN sys_dept.dept_name IS '部门名称';
COMMENT ON COLUMN sys_dept.order_num IS '显示顺序';
COMMENT ON COLUMN sys_dept.leader IS '负责人';
COMMENT ON COLUMN sys_dept.phone IS '联系电话';
COMMENT ON COLUMN sys_dept.email IS '邮箱';
COMMENT ON COLUMN sys_dept.status IS '部门状态（0正常 1停用）';
COMMENT ON COLUMN sys_dept.del_flag IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN sys_dept.create_by IS '创建者';
COMMENT ON COLUMN sys_dept.create_time IS '创建时间';
COMMENT ON COLUMN sys_dept.update_by IS '更新者';
COMMENT ON COLUMN sys_dept.update_time IS '更新时间';

-- 添加字段注释 - sys_user
COMMENT ON COLUMN sys_user.user_id IS '用户ID';
COMMENT ON COLUMN sys_user.dept_id IS '部门ID';
COMMENT ON COLUMN sys_user.user_name IS '用户账号';
COMMENT ON COLUMN sys_user.nick_name IS '用户昵称';
COMMENT ON COLUMN sys_user.user_type IS '用户类型（00系统用户）';
COMMENT ON COLUMN sys_user.email IS '用户邮箱';
COMMENT ON COLUMN sys_user.phonenumber IS '手机号码';
COMMENT ON COLUMN sys_user.sex IS '用户性别（0男 1女 2未知）';
COMMENT ON COLUMN sys_user.avatar IS '头像地址';
COMMENT ON COLUMN sys_user.password IS '密码';
COMMENT ON COLUMN sys_user.status IS '账号状态（0正常 1停用）';
COMMENT ON COLUMN sys_user.del_flag IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN sys_user.login_ip IS '最后登录IP';
COMMENT ON COLUMN sys_user.login_date IS '最后登录时间';
COMMENT ON COLUMN sys_user.pwd_update_date IS '密码最后更新时间';
COMMENT ON COLUMN sys_user.create_by IS '创建者';
COMMENT ON COLUMN sys_user.create_time IS '创建时间';
COMMENT ON COLUMN sys_user.update_by IS '更新者';
COMMENT ON COLUMN sys_user.update_time IS '更新时间';
COMMENT ON COLUMN sys_user.remark IS '备注';

-- 添加字段注释 - sys_role
COMMENT ON COLUMN sys_role.role_id IS '角色ID';
COMMENT ON COLUMN sys_role.role_name IS '角色名称';
COMMENT ON COLUMN sys_role.role_key IS '角色权限字符串';
COMMENT ON COLUMN sys_role.role_sort IS '显示顺序';
COMMENT ON COLUMN sys_role.data_scope IS '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）';
COMMENT ON COLUMN sys_role.menu_check_strictly IS '菜单树选择项是否关联显示';
COMMENT ON COLUMN sys_role.dept_check_strictly IS '部门树选择项是否关联显示';
COMMENT ON COLUMN sys_role.status IS '角色状态（0正常 1停用）';
COMMENT ON COLUMN sys_role.del_flag IS '删除标志（0代表存在 2代表删除）';
COMMENT ON COLUMN sys_role.create_by IS '创建者';
COMMENT ON COLUMN sys_role.create_time IS '创建时间';
COMMENT ON COLUMN sys_role.update_by IS '更新者';
COMMENT ON COLUMN sys_role.update_time IS '更新时间';
COMMENT ON COLUMN sys_role.remark IS '备注';

-- 添加索引
CREATE INDEX idx_sys_oper_log_bt ON sys_oper_log (business_type);
CREATE INDEX idx_sys_oper_log_s ON sys_oper_log (status);
CREATE INDEX idx_sys_oper_log_ot ON sys_oper_log (oper_time);
CREATE INDEX idx_sys_logininfor_s ON sys_logininfor (status);
CREATE INDEX idx_sys_logininfor_lt ON sys_logininfor (login_time);

-- 添加唯一约束
ALTER TABLE sys_dict_type ADD CONSTRAINT uk_dict_type UNIQUE (dict_type);

COMMIT;
