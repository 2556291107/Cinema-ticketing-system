/*
Navicat MySQL Data Transfer

Source Server         : localhost
Source Server Version : 80040
Source Host           : localhost:3306
Source Database       : testa

Target Server Type    : MYSQL
Target Server Version : 80040
File Encoding         : 65001

Date: 2024-12-18 11:29:25
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for `book`
-- ----------------------------
DROP TABLE IF EXISTS `book`;
CREATE TABLE `book` (
  `bid` int NOT NULL AUTO_INCREMENT,
  `isbn` char(20) NOT NULL,
  `bname` char(40) DEFAULT NULL,
  `bclass` char(6) DEFAULT NULL,
  `room` char(16) DEFAULT NULL,
  `price` decimal(6,1) DEFAULT NULL,
  `author` char(16) DEFAULT NULL,
  `remainder` int DEFAULT NULL,
  `flag` char(6) DEFAULT NULL,
  PRIMARY KEY (`bid`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of book
-- ----------------------------
INSERT INTO `book` VALUES ('1', '1', 'java', '01', '1', '123.5', 'aaa', '2', null);
INSERT INTO `book` VALUES ('2', '10', '长征', '02', '02', '56.0', '王树增', '23', null);
INSERT INTO `book` VALUES ('3', '12', '1', '10', '2', '3.0', '3', '4', null);
INSERT INTO `book` VALUES ('4', '13', '大棋局', '05', '01', '16.0', 'ay', '23', null);
INSERT INTO `book` VALUES ('5', '2', 'c++', '07', '1', '234.5', 'sss', '3', null);
INSERT INTO `book` VALUES ('6', '3', 'python', '05', '2', '126.7', 'ddd', '4', null);
INSERT INTO `book` VALUES ('7', '4', 'Basic', '02', '301', '23.0', 'liuy', '32', null);
INSERT INTO `book` VALUES ('8', '5', 'Basic', '11', '301', '23.0', 'liuy', '32', null);
INSERT INTO `book` VALUES ('9', '6', 'Basic1', '07', '1', '23.0', 'liuy', '32', null);
INSERT INTO `book` VALUES ('10', '7', 'aaaaaaaa', '02', '33', '12.3', 'toms', '12', null);
INSERT INTO `book` VALUES ('11', '8', 'ccccc', '08', '301', '13.0', 'aaa', '12', null);
INSERT INTO `book` VALUES ('12', '9', '红星闪耀', '02', '301', '53.0', 'aaa', '12', null);

-- ----------------------------
-- Table structure for `booktype`
-- ----------------------------
DROP TABLE IF EXISTS `booktype`;
CREATE TABLE `booktype` (
  `tcode` char(20) NOT NULL DEFAULT '',
  `tname` char(20) DEFAULT NULL,
  PRIMARY KEY (`tcode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of booktype
-- ----------------------------
INSERT INTO `booktype` VALUES ('01', '计算机');
INSERT INTO `booktype` VALUES ('02', '历史');
INSERT INTO `booktype` VALUES ('03', '建筑');
INSERT INTO `booktype` VALUES ('04', '地理');
INSERT INTO `booktype` VALUES ('05', '天文');
INSERT INTO `booktype` VALUES ('06', '化工');
INSERT INTO `booktype` VALUES ('07', '数学');
INSERT INTO `booktype` VALUES ('08', '机械');
INSERT INTO `booktype` VALUES ('09', '生物');
INSERT INTO `booktype` VALUES ('10', '电子');
INSERT INTO `booktype` VALUES ('11', '大学');

-- ----------------------------
-- Table structure for `cart`
-- ----------------------------
DROP TABLE IF EXISTS `cart`;
CREATE TABLE `cart` (
  `cid` int NOT NULL AUTO_INCREMENT,
  `uid` int DEFAULT NULL,
  `bid` char(15) DEFAULT NULL,
  `intime` datetime DEFAULT NULL,
  PRIMARY KEY (`cid`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of cart
-- ----------------------------
INSERT INTO `cart` VALUES ('1', '1', '1', '2024-10-06 11:04:19');
INSERT INTO `cart` VALUES ('2', '1', '2', '2024-10-06 11:15:24');
INSERT INTO `cart` VALUES ('3', '1', '1', '2024-10-06 11:16:35');
INSERT INTO `cart` VALUES ('4', '1', '3', '2024-10-06 11:17:09');
INSERT INTO `cart` VALUES ('5', '1', '2', '2024-10-06 11:18:29');
INSERT INTO `cart` VALUES ('6', '1', '4', '2024-10-06 11:23:31');
INSERT INTO `cart` VALUES ('7', '1', '2', '2024-10-06 11:25:53');
INSERT INTO `cart` VALUES ('8', '1', '3', '2024-10-06 11:27:44');
INSERT INTO `cart` VALUES ('9', '1', '4', '2024-10-06 11:28:03');
INSERT INTO `cart` VALUES ('10', '1', '5', '2024-10-06 11:32:59');
INSERT INTO `cart` VALUES ('11', '1', '12', '2024-10-06 11:34:24');
INSERT INTO `cart` VALUES ('12', '1', '2', '2024-10-06 11:36:07');
INSERT INTO `cart` VALUES ('13', '1', '1', '2024-11-14 10:17:59');

-- ----------------------------
-- Table structure for `dept`
-- ----------------------------
DROP TABLE IF EXISTS `dept`;
CREATE TABLE `dept` (
  `did` char(8) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `dname` char(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  PRIMARY KEY (`did`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of dept
-- ----------------------------
INSERT INTO `dept` VALUES ('1', '耳鼻喉科');
INSERT INTO `dept` VALUES ('10', '呼吸科');
INSERT INTO `dept` VALUES ('11', '新生儿病区');
INSERT INTO `dept` VALUES ('12', '中西医结合科');
INSERT INTO `dept` VALUES ('13', '重症医学科');
INSERT INTO `dept` VALUES ('14', '心电图室');
INSERT INTO `dept` VALUES ('2', '神经科');
INSERT INTO `dept` VALUES ('3', '骨科');
INSERT INTO `dept` VALUES ('4', '皮肤科');
INSERT INTO `dept` VALUES ('5', '脑外科');
INSERT INTO `dept` VALUES ('6', '眼科');
INSERT INTO `dept` VALUES ('7', '消化科');
INSERT INTO `dept` VALUES ('8', '血液科');
INSERT INTO `dept` VALUES ('9', '肠胃科');

-- ----------------------------
-- Table structure for `orders`
-- ----------------------------
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders` (
  `oid` int NOT NULL AUTO_INCREMENT,
  `uid` int DEFAULT NULL,
  `bid` int DEFAULT NULL,
  `otime` datetime DEFAULT NULL,
  `ptime` datetime DEFAULT NULL,
  `address` varchar(50) DEFAULT NULL,
  `receiver` char(10) DEFAULT NULL,
  `price` decimal(10,2) DEFAULT NULL,
  `phone` char(15) DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  `amount` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`oid`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of orders
-- ----------------------------
INSERT INTO `orders` VALUES ('3', '1', '2', '2023-10-15 18:05:51', '2023-10-15 18:05:51', '石家庄', '李白', '56.00', '李白', '1', '140.00');
INSERT INTO `orders` VALUES ('4', '1', '2', '2023-10-15 18:26:43', '2023-10-15 18:26:43', '石家庄桥西区新市南路', '李白', '56.00', '李白', '1', '56.00');
INSERT INTO `orders` VALUES ('5', '1', '2', '2023-10-15 18:32:49', '2023-10-15 18:32:49', '4455', '1223', '56.00', '123', '1', '56.00');
INSERT INTO `orders` VALUES ('6', '1', '2', '2023-10-15 18:38:58', '2023-10-15 18:38:58', '4455', '1223', '56.00', '123', '1', '56.00');
INSERT INTO `orders` VALUES ('7', '1', '2', '2023-10-15 19:07:47', '2023-10-15 19:07:47', '780', '123', '56.00', '345', '1', '56.00');
INSERT INTO `orders` VALUES ('8', '1', '2', '2023-10-16 00:12:10', '2023-10-16 00:12:10', '3', '1', '56.00', '2', '1', '56.00');
INSERT INTO `orders` VALUES ('9', '1', '1', '2023-10-16 00:30:38', '2023-10-16 00:30:38', 'sjz', 'b', '123.50', 'c', '1', '123.50');
INSERT INTO `orders` VALUES ('10', '1', '3', '2023-10-16 00:39:47', '2023-10-16 00:39:47', 'c', 'a', '3.00', 'b', '1', '3.00');
INSERT INTO `orders` VALUES ('11', '1', '2', '2023-10-16 06:30:21', '2023-10-16 06:30:21', 'c', 'a', '56.00', 'b', '1', '56.00');
INSERT INTO `orders` VALUES ('12', '1', '2', '2023-10-16 06:32:05', '2023-10-16 06:32:05', 'c', 'a', '56.00', 'b', '1', '56.00');
INSERT INTO `orders` VALUES ('13', '1', '3', '2023-10-16 06:34:05', '2023-10-16 06:34:05', 'c', 'a', '3.00', 'b', '1', '3.00');
INSERT INTO `orders` VALUES ('14', '1', '5', '2023-10-16 06:41:48', '2023-10-16 06:41:48', 'c', 'a', '234.50', 'b', '1', '234.50');
INSERT INTO `orders` VALUES ('15', '1', '5', '2023-10-16 06:47:43', '2023-10-16 06:47:43', 'cc', 'aa', '234.50', 'bb', '1', '234.50');
INSERT INTO `orders` VALUES ('16', '1', '3', '2023-10-16 06:49:37', '2023-10-16 06:49:37', 'cc', 'aa', '3.00', 'bb', '1', '3.00');
INSERT INTO `orders` VALUES ('17', '1', '2', '2023-10-16 06:51:27', '2023-10-16 06:51:27', 'sjz', 'a', '56.00', 'b', '1', '56.00');
INSERT INTO `orders` VALUES ('18', '1', '5', '2023-10-16 06:57:23', '2023-10-16 06:57:23', 'sjz', 'a', '234.50', '', '1', '234.50');
INSERT INTO `orders` VALUES ('19', '1', '1', '2023-10-17 21:52:22', '2023-10-17 21:52:22', '石家庄学府路47号', '龙泉湖', '123.50', '13333345', '1', '123.50');
INSERT INTO `orders` VALUES ('20', '1', '2', '2023-10-17 21:52:31', '2023-10-17 21:52:31', '石家庄学府路47号', '龙泉湖', '56.00', '13333345', '1', '56.00');
INSERT INTO `orders` VALUES ('21', '1', '2', '2023-10-17 22:10:11', '2023-10-17 22:10:11', '石家庄学府路', '珍珠滩', '56.00', '32232', '1', '56.00');
INSERT INTO `orders` VALUES ('22', '1', '12', '2024-10-06 19:23:14', '2024-10-06 19:23:14', '2', '1', '53.00', '3', '4', '5.00');
INSERT INTO `orders` VALUES ('23', '1', '1', '2024-10-06 20:41:21', '2024-10-06 20:41:21', '石家庄胜利小区', '刘磊', '123.50', '13903114589', '2', '260.00');

-- ----------------------------
-- Table structure for `ticket`
-- ----------------------------
DROP TABLE IF EXISTS `ticket`;
CREATE TABLE `ticket` (
  `ticid` int NOT NULL,
  `ticname` char(40) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `tid` char(8) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `price` decimal(6,2) DEFAULT NULL,
  `producer` char(30) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `director` char(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `intro` char(250) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  PRIMARY KEY (`ticid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of ticket
-- ----------------------------
INSERT INTO `ticket` VALUES ('1', '长津湖', '08', '22.60', '华为', '陈凯歌', '该片于2021年9月30日在中国大陆上映。该片以抗美援朝战争第二次战役中的长津湖战役为背景，讲述了在极寒严酷环境下，中国人民志愿军东线作战部队凭着钢铁意志和英勇无畏的战斗精神，扭转战场态势，为长津湖战役胜利作出重要贡献的故事。');
INSERT INTO `ticket` VALUES ('2', '熊出没', '05', '33.00', '抖音', '刘思铭', '熊大和熊二，吉吉国王');
INSERT INTO `ticket` VALUES ('3', '流浪地球', '01', '15.00', '阿里', '郭帆', '简介。。。。。。');
INSERT INTO `ticket` VALUES ('5', '煎饼侠', '04', '40.00', '阿里', '大鹏', '简介');
INSERT INTO `ticket` VALUES ('6', '霸王别姬', '03', '66.11', '抖音', '陈凯歌', '简介：......');
INSERT INTO `ticket` VALUES ('7', '复仇者联盟', '01', '33.20', '好莱坞', '安东尼', '简介：......');
INSERT INTO `ticket` VALUES ('8', '逆时营救', '01', '33.33', '天下', '杨幂', '简介：......');

-- ----------------------------
-- Table structure for `ticketcart`
-- ----------------------------
DROP TABLE IF EXISTS `ticketcart`;
CREATE TABLE `ticketcart` (
  `tcid` int NOT NULL AUTO_INCREMENT,
  `uid` int DEFAULT NULL,
  `ticid` int DEFAULT NULL,
  `intime` datetime DEFAULT NULL,
  PRIMARY KEY (`tcid`)
) ENGINE=InnoDB AUTO_INCREMENT=40 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of ticketcart
-- ----------------------------
INSERT INTO `ticketcart` VALUES ('18', '1', '1', '2024-11-14 12:13:04');
INSERT INTO `ticketcart` VALUES ('20', '1', '123', '2024-11-14 14:08:29');
INSERT INTO `ticketcart` VALUES ('31', '1', '106', '2024-11-14 16:19:23');
INSERT INTO `ticketcart` VALUES ('32', '1', '777', '2024-11-14 16:19:26');
INSERT INTO `ticketcart` VALUES ('34', '1', '5', '2024-11-14 16:24:11');
INSERT INTO `ticketcart` VALUES ('35', '1', '1', '2024-11-19 16:51:02');
INSERT INTO `ticketcart` VALUES ('36', '1', '999', '2024-11-27 16:34:05');
INSERT INTO `ticketcart` VALUES ('37', '1', '3', '2024-11-28 14:07:48');
INSERT INTO `ticketcart` VALUES ('38', '1', '3', '2024-11-28 14:07:52');
INSERT INTO `ticketcart` VALUES ('39', '1', '6', '2024-11-28 14:07:55');

-- ----------------------------
-- Table structure for `ticketorders`
-- ----------------------------
DROP TABLE IF EXISTS `ticketorders`;
CREATE TABLE `ticketorders` (
  `oid` int NOT NULL AUTO_INCREMENT,
  `uid` int DEFAULT NULL,
  `ticid` int DEFAULT NULL,
  `otime` datetime DEFAULT NULL,
  `ptime` datetime DEFAULT NULL,
  `receiver` char(10) DEFAULT NULL,
  `price` decimal(10,2) DEFAULT NULL,
  `cphone` char(15) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  `amount` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`oid`)
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of ticketorders
-- ----------------------------
INSERT INTO `ticketorders` VALUES ('24', '1', '2', '2024-11-14 13:07:54', '2024-11-14 13:07:54', '张三', '33.00', '153', '1', '33.00');
INSERT INTO `ticketorders` VALUES ('25', '1', '1', '2024-11-14 14:02:38', '2024-11-14 14:02:38', '李四', '22.60', '137', '1', '22.60');
INSERT INTO `ticketorders` VALUES ('26', '1', '5', '2024-11-14 16:24:37', '2024-11-14 16:24:37', '王五', '40.00', '123', '1', '40.00');
INSERT INTO `ticketorders` VALUES ('27', '1', '777', '2024-11-14 16:26:04', '2024-11-14 16:26:04', '蔡君', '33.20', '250', '1', '30.00');
INSERT INTO `ticketorders` VALUES ('28', '1', '6', '2024-11-28 14:09:54', '2024-11-28 14:09:54', '熊大', '66.11', '123456', '1', '100.00');
INSERT INTO `ticketorders` VALUES ('29', '1', '1', '2024-12-12 14:32:48', '2024-12-12 14:32:48', '1', '22.60', '111', '1', '1111.00');

-- ----------------------------
-- Table structure for `tickettype`
-- ----------------------------
DROP TABLE IF EXISTS `tickettype`;
CREATE TABLE `tickettype` (
  `tid` char(8) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `tname` char(10) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci DEFAULT NULL,
  PRIMARY KEY (`tid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Records of tickettype
-- ----------------------------
INSERT INTO `tickettype` VALUES ('01', '科幻');
INSERT INTO `tickettype` VALUES ('02', '动作');
INSERT INTO `tickettype` VALUES ('03', '古装');
INSERT INTO `tickettype` VALUES ('04', '喜剧');
INSERT INTO `tickettype` VALUES ('05', '动画');
INSERT INTO `tickettype` VALUES ('06', '冒险');
INSERT INTO `tickettype` VALUES ('07', '爱情');
INSERT INTO `tickettype` VALUES ('08', '警匪战争');
INSERT INTO `tickettype` VALUES ('09', '灾难史诗');
INSERT INTO `tickettype` VALUES ('10', '恐怖悬疑');

-- ----------------------------
-- Table structure for `users`
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users` (
  `uid` int NOT NULL AUTO_INCREMENT,
  `uname` char(20) DEFAULT NULL,
  `upass` char(20) DEFAULT NULL,
  `uaddress` varchar(100) DEFAULT NULL,
  `phone` char(20) DEFAULT NULL,
  `gender` char(2) DEFAULT NULL,
  `did` char(8) DEFAULT NULL,
  `tconame` char(20) DEFAULT NULL,
  `hobby` char(20) DEFAULT NULL,
  PRIMARY KEY (`uid`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb3 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES ('1', '刘柳', '123', '常州石家庄', '123', '男', '1', '中国电信', '编码,旅游,文学');
INSERT INTO `users` VALUES ('2', '张三', '123', '绍兴', '124', '女', '4', '中国联通', '编码,旅游,体育');
INSERT INTO `users` VALUES ('3', '王维', '123', '苏州', '125', '女', '9', '其他', '编码,旅游,体育');
INSERT INTO `users` VALUES ('8', '刘欣茹', '123', '张家口', '126', '女', '14', '中国移动', '体育');
INSERT INTO `users` VALUES ('10', '苏大强', '123', '邢台', '127', '男', '13', '中国联通', '旅游');
INSERT INTO `users` VALUES ('11', '李白', '123', '德阳', '128', '男', '10', '中国电信', '编码,体育');
INSERT INTO `users` VALUES ('12', '高适', '123', '石家庄', '129', '女', '9', '中国联通', '编码');
INSERT INTO `users` VALUES ('15', '双丰收', '123', '双声道', '130', '男', '12', '中国联通', '体育,社会服务');
