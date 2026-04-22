CREATE DATABASE IF NOT EXISTS `cakeshop` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `cakeshop`;

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码',
  `phone` varchar(20) NULL DEFAULT NULL COMMENT '联系电话',
  `address` varchar(200) NULL DEFAULT NULL COMMENT '联系地址',
  `role` int(11) NULL DEFAULT 0 COMMENT '角色：0普通用户 1管理员',
  `balance` decimal(10, 2) NOT NULL DEFAULT 0.00 COMMENT '账户余额',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, 'admin', '123456', '13800138000', 'Cake Shop Admin Office', 1, 99999.00, now());
INSERT INTO `users` VALUES (2, 'testuser', '123456', '13900139000', 'Test Address 123', 0, 1000.00, now());

-- ----------------------------
-- Table structure for products
-- ----------------------------
DROP TABLE IF EXISTS `products`;
CREATE TABLE `products`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL COMMENT '蛋糕名称',
  `description` text NULL COMMENT '蛋糕描述',
  `price` decimal(10, 2) NOT NULL COMMENT '价格',
  `stock` int(11) NOT NULL DEFAULT 0 COMMENT '库存',
  `image_url` varchar(255) NULL DEFAULT NULL COMMENT '图片链接',
  `category_id` int(11) NULL DEFAULT 1 COMMENT '分类ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '上架时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '商品表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of products
-- ----------------------------
INSERT INTO `products` VALUES (1, '黑森林蛋糕', '经典的黑森林慕斯，融合樱桃与巧克力的甘甜的口感。', 198.00, 50, 'https://foodish-api.com/images/dessert/dessert1.jpg', 1, now());
INSERT INTO `products` VALUES (2, '草莓千层', '新鲜草莓夹心，绵密可口，甜而不腻。', 158.00, 30, 'https://foodish-api.com/images/dessert/dessert2.jpg', 1, now());
INSERT INTO `products` VALUES (3, '提拉米苏', '意大利经典甜点，带有淡淡的咖啡与朗姆酒香。', 128.00, 100, 'https://foodish-api.com/images/dessert/dessert3.jpg', 1, now());
INSERT INTO `products` VALUES (4, '纽约重芝士', '经典纽约重芝士，饼底酥脆，浓郁奶香。', 168.00, 40, 'https://foodish-api.com/images/dessert/dessert4.jpg', 1, now());
INSERT INTO `products` VALUES (5, '蓝莓慕斯', '清新蓝莓果酱搭配轻盈慕斯，酸甜解腻。', 148.00, 20, 'https://foodish-api.com/images/dessert/dessert5.jpg', 1, now());
INSERT INTO `products` VALUES (6, '巧克力熔岩', '爆浆巧克力，浓郁可可风味，加热食用更佳。', 118.00, 60, 'https://foodish-api.com/images/dessert/dessert6.jpg', 1, now());
INSERT INTO `products` VALUES (7, '芒果冰心蛋糕', '顺滑芒果果泥，搭配椰脆底，充满热带风情。', 138.00, 45, 'https://foodish-api.com/images/dessert/dessert7.jpg', 1, now());
INSERT INTO `products` VALUES (8, '抹茶红豆瑞士卷', '优选宇治抹茶搭配甜蜜红豆，清新不甜腻。', 98.00, 80, 'https://foodish-api.com/images/dessert/dessert8.jpg', 1, now());
INSERT INTO `products` VALUES (9, '法式拿破仑酥', '层出不穷的酥脆千层搭配香草卡仕达酱，层次绝妙。', 188.00, 25, 'https://foodish-api.com/images/dessert/dessert9.jpg', 1, now());
INSERT INTO `products` VALUES (10, '焦糖玛奇朵蛋糕', '微苦咖啡与甜蜜海盐焦糖的完美碰撞。', 178.00, 35, 'https://foodish-api.com/images/dessert/dessert1.jpg0', 1, now());
INSERT INTO `products` VALUES (11, '玫瑰荔枝覆盆子', '浪漫玫瑰荔枝香，融合酸甜的覆盆子果酱，高端优雅。', 258.00, 15, 'https://foodish-api.com/images/dessert/dessert1.jpg1', 1, now());
INSERT INTO `products` VALUES (12, '栗子蒙布朗', '秋季限定特供，细腻的法式栗子泥。', 218.00, 20, 'https://foodish-api.com/images/dessert/dessert1.jpg2', 1, now());
INSERT INTO `products` VALUES (13, '伯爵红茶海绵蛋糕', '浓郁的伯爵茶香，松软可口。', 108.00, 55, 'https://foodish-api.com/images/dessert/dessert1.jpg3', 1, now());

-- ----------------------------
-- Table structure for carts
-- ----------------------------
DROP TABLE IF EXISTS `carts`;
CREATE TABLE `carts`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL COMMENT '用户ID',
  `product_id` int(11) NOT NULL COMMENT '商品ID',
  `quantity` int(11) NOT NULL DEFAULT 1 COMMENT '数量',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '购物车表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for orders
-- ----------------------------
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NOT NULL COMMENT '用户ID',
  `order_no` varchar(50) NOT NULL COMMENT '订单流水号',
  `total_amount` decimal(10, 2) NOT NULL COMMENT '总金额',
  `status` int(11) NOT NULL DEFAULT 0 COMMENT '订单状态：0未支付，1已支付，2已发货，3已完成',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '订单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for order_items
-- ----------------------------
DROP TABLE IF EXISTS `order_items`;
CREATE TABLE `order_items`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `order_id` int(11) NOT NULL COMMENT '订单ID',
  `product_id` int(11) NOT NULL COMMENT '商品ID',
  `quantity` int(11) NOT NULL COMMENT '购买数量',
  `price` decimal(10, 2) NOT NULL COMMENT '购买时单价',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '订单明细表' ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;
