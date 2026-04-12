USE game_trade;

INSERT INTO users(username, password, role) VALUES
('admin', 'e10adc3949ba59abbe56e057f20f883e', '管理员');

INSERT INTO yonghu(username, password, yonghu_name, yonghu_phone, yonghu_email, new_money, yonghu_sum_jifen, yonghu_new_jifen, huiyuandengji_types, yonghu_types)
VALUES
('user1', 'e10adc3949ba59abbe56e057f20f883e', '测试用户', '13800000000', 'user1@test.com', 1000.00, 0.00, 0.00, 1, 1);

INSERT INTO gonggao(gonggao_name, gonggao_types, gonggao_content)
VALUES ('系统公告', 1, '欢迎使用游戏交易系统');
