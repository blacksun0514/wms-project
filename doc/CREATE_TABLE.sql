CREATE DATABASE IF NOT EXISTS `wms_db` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `wms_db`;

CREATE TABLE `warehouse_type` (
  `type_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '类型ID',
  `type_name` varchar(32) NOT NULL COMMENT '仓库类型名称',
  `remark` varchar(128) DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='仓库类型表';

CREATE TABLE `warehouse` (
  `warehouse_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '仓库ID',
  `warehouse_name` varchar(32) NOT NULL COMMENT '仓库名称',
  `type_id` int(11) NOT NULL COMMENT '关联仓库类型ID',
  `max_capacity` double NOT NULL DEFAULT '0' COMMENT '仓库最大存储量',
  PRIMARY KEY (`warehouse_id`),
  KEY `idx_type_id` (`type_id`),
  CONSTRAINT `fk_warehouse_type` FOREIGN KEY (`type_id`) REFERENCES `warehouse_type` (`type_id`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='仓库信息表';

CREATE TABLE `location` (
  `loc_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '货位ID',
  `warehouse_id` int(11) NOT NULL COMMENT '所属仓库ID',
  `loc_name` varchar(32) NOT NULL COMMENT '货位名称',
  `single_max_num` double NOT NULL DEFAULT '0' COMMENT '货位最大存储量',
  `area_type` varchar(16) NOT NULL DEFAULT '常规区' COMMENT '区域类型',
  PRIMARY KEY (`loc_id`),
  KEY `idx_warehouse_id` (`warehouse_id`),
  CONSTRAINT `fk_location_warehouse` FOREIGN KEY (`warehouse_id`) REFERENCES `warehouse` (`warehouse_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='货位表';

CREATE TABLE `product_param` (
  `product_code` varchar(64) NOT NULL COMMENT '产品图号',
  `min_stock` double NOT NULL DEFAULT '0' COMMENT '最低库存（低储）',
  `max_stock` double NOT NULL DEFAULT '0' COMMENT '最高库存（高储）',
  `store_deadline` int(11) NOT NULL DEFAULT '30' COMMENT '最大存储天数',
  PRIMARY KEY (`product_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='产品库存参数表';

CREATE TABLE `cost_param` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `global_coeff` decimal(5,2) NOT NULL DEFAULT '1.00' COMMENT '全局成本系数',
  `product_code` varchar(64) NOT NULL COMMENT '产品图号',
  `product_coeff` decimal(5,2) NOT NULL DEFAULT '1.00' COMMENT '产品成本系数',
  PRIMARY KEY (`id`),
  KEY `idx_product_code` (`product_code`),
  CONSTRAINT `fk_cost_param_product` FOREIGN KEY (`product_code`) REFERENCES `product_param` (`product_code`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='成本参数表';

CREATE TABLE `in_stock_order` (
  `order_no` varchar(32) NOT NULL COMMENT '入库批次单号',
  `warehouse_id` int(11) NOT NULL COMMENT '仓库ID',
  `product_code` varchar(64) NOT NULL COMMENT '产品图号',
  `num` double NOT NULL DEFAULT '0' COMMENT '入库数量',
  `price` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '入库单价',
  `check_result` varchar(16) NOT NULL DEFAULT '不合格' COMMENT '质检结果',
  `status` varchar(16) NOT NULL DEFAULT '假入库' COMMENT '入库状态',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`order_no`),
  KEY `idx_warehouse_id` (`warehouse_id`),
  KEY `idx_product_code` (`product_code`),
  KEY `idx_create_time` (`create_time`),
  CONSTRAINT `fk_instock_warehouse` FOREIGN KEY (`warehouse_id`) REFERENCES `warehouse` (`warehouse_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_instock_product` FOREIGN KEY (`product_code`) REFERENCES `product_param` (`product_code`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='入库单表';

CREATE TABLE `out_stock_order` (
  `order_no` varchar(32) NOT NULL COMMENT '出库批次单号（唯一标识）',
  `warehouse_id` int(11) NOT NULL COMMENT '出库仓库ID，关联仓库表',
  `product_code` varchar(64) NOT NULL COMMENT '出库产品图号',
  `num` double NOT NULL DEFAULT '0' COMMENT '出库数量，必须大于0',
  `price` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '出库单价',
  `batch_no` varchar(32) NOT NULL COMMENT '出库对应入库批次号（FIFO匹配）',
  `out_type` varchar(16) NOT NULL DEFAULT '领料出库' COMMENT '出库类型（领料出库/销售出库）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '单据创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '单据更新时间',
  PRIMARY KEY (`order_no`),
  KEY `idx_warehouse_id` (`warehouse_id`),
  KEY `idx_product_code` (`product_code`),
  KEY `idx_batch_no` (`batch_no`),
  KEY `idx_create_time` (`create_time`),
  CONSTRAINT `fk_outstock_warehouse` FOREIGN KEY (`warehouse_id`) REFERENCES `warehouse` (`warehouse_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_outstock_product` FOREIGN KEY (`product_code`) REFERENCES `product_param` (`product_code`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='出库单表';

CREATE TABLE `return_stock_order` (
  `return_no` varchar(32) NOT NULL COMMENT '退库单号，唯一标识',
  `warehouse_id` int(11) NOT NULL COMMENT '退库目标仓库ID',
  `product_code` varchar(64) NOT NULL COMMENT '退库产品图号',
  `num` double NOT NULL DEFAULT '0' COMMENT '退库数量，大于0',
  `origin_order_no` varchar(32) NOT NULL COMMENT '关联原始出库单号',
  `return_type` varchar(16) NOT NULL DEFAULT '车间退库' COMMENT '退库类型（车间退库/销售退库）',
  `check_result` varchar(16) NOT NULL DEFAULT '合格' COMMENT '退库质检结果',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '退库单创建时间',
  PRIMARY KEY (`return_no`),
  KEY `idx_warehouse_id` (`warehouse_id`),
  KEY `idx_product_code` (`product_code`),
  KEY `idx_origin_order_no` (`origin_order_no`),
  CONSTRAINT `fk_return_warehouse` FOREIGN KEY (`warehouse_id`) REFERENCES `warehouse` (`warehouse_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_return_product` FOREIGN KEY (`product_code`) REFERENCES `product_param` (`product_code`) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='退库单表';

CREATE TABLE `stock_ledger` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '台账主键ID',
  `warehouse_id` int(11) NOT NULL COMMENT '所属仓库ID',
  `product_code` varchar(64) NOT NULL COMMENT '产品图号',
  `batch_no` varchar(32) NOT NULL COMMENT '产品批次号',
  `stock_num` double NOT NULL DEFAULT '0' COMMENT '当前库存数量',
  `unit_price` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '批次入库单价',
  `stock_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '库存入库时间',
  `update_time` datetime DEFAULT NULL COMMENT '库存数据更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_warehouse_id` (`warehouse_id`),
  KEY `idx_product_code` (`product_code`),
  KEY `idx_batch_no` (`batch_no`),
  KEY `idx_stock_time` (`stock_time`),
  CONSTRAINT `fk_ledger_warehouse` FOREIGN KEY (`warehouse_id`) REFERENCES `warehouse` (`warehouse_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_ledger_product` FOREIGN KEY (`product_code`) REFERENCES `product_param` (`product_code`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='库存台账表';

CREATE TABLE `stock_warn_record` (
  `warn_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '预警记录主键ID',
  `product_code` varchar(64) NOT NULL COMMENT '预警产品图号',
  `warehouse_id` int(11) NOT NULL COMMENT '预警所属仓库ID',
  `warn_type` varchar(16) NOT NULL COMMENT '预警类型（低储预警/超储预警/超期预警）',
  `stock_num` double NOT NULL DEFAULT '0' COMMENT '当前预警库存数量',
  `warn_status` varchar(16) NOT NULL DEFAULT '未处理' COMMENT '预警状态（未处理/已处理）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '预警生成时间',
  `handle_time` datetime DEFAULT NULL COMMENT '预警处理完成时间',
  PRIMARY KEY (`warn_id`),
  KEY `idx_product_code` (`product_code`),
  KEY `idx_warehouse_id` (`warehouse_id`),
  KEY `idx_warn_type` (`warn_type`),
  KEY `idx_warn_status` (`warn_status`),
  KEY `idx_create_time` (`create_time`),
  CONSTRAINT `fk_warn_product` FOREIGN KEY (`product_code`) REFERENCES `product_param` (`product_code`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_warn_warehouse` FOREIGN KEY (`warehouse_id`) REFERENCES `warehouse` (`warehouse_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='预警记录表';

CREATE TABLE `sys_user` (
  `user_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '用户唯一ID',
  `username` varchar(32) NOT NULL COMMENT '登录账号，唯一',
  `password` varchar(64) NOT NULL COMMENT '登录密码（加密存储）',
  `real_name` varchar(32) NOT NULL COMMENT '用户真实姓名',
  `role_type` varchar(16) NOT NULL DEFAULT '仓库管理员' COMMENT '用户角色（仓库管理员/数据管理员/仓库经理）',
  `phone` varchar(11) DEFAULT '' COMMENT '联系电话',
  `status` varchar(16) NOT NULL DEFAULT '正常' COMMENT '账号状态（正常/禁用）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '账号创建时间',
  `last_login_time` datetime DEFAULT NULL COMMENT '最后登录时间',
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_role_type` (`role_type`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统用户表';