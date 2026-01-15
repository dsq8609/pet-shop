USE jpetstore;

INSERT INTO category(category_id, name, description) VALUES
('FISH','鱼类','畅销观赏鱼，适合家庭水族'),
('DOGS','犬类','常见家庭犬，陪伴亲子'),
('CATS','猫类','亲和力强的家养猫咪'),
('BIRDS','鸟类','鸣声悦耳的小鸟'),
('SMAL','小型宠物','仓鼠、荷兰猪等小宠'),
('ACCESS','配件','宠物用品配件');

INSERT INTO product(product_id, category_id, name, description) VALUES
('FI-GL-01','FISH','金鱼','传统吉祥观赏鱼'),
('FI-GP-01','FISH','孔雀鱼','色彩丰富易养'),
('FI-BT-01','FISH','热带斗鱼','缤纷斗尾'),
('K9-LR-01','DOGS','金毛','温顺家庭犬'),
('K9-LB-01','DOGS','拉布拉多','亲子好伙伴'),
('K9-HS-01','DOGS','哈士奇','运动型雪橇犬'),
('CT-PO-01','CATS','波斯猫','温顺毛长'),
('CT-MA-01','CATS','狸花猫','活泼机灵'),
('CT-OR-01','CATS','橙猫','亲近人类'),
('BR-CP-01','BIRDS','虎皮鹦鹉','色彩鲜亮'),
('BR-GB-01','BIRDS','金丝雀','鸣声悦耳'),
('SM-GP-01','SMAL','荷兰猪','亲子互动小宠'),
('SM-RB-01','SMAL','荷兰兔','安静暖心'),
('ACCESS-01','ACCESS','智能猫砂盆','自动清理'),
('ACCESS-02','ACCESS','狗粮储藏桶','密封防潮');

INSERT INTO item(item_id, product_id, name, description, image_url, list_price, quantity) VALUES
('EST-1','FI-GL-01','金鱼成群','活泼尾鳍','static/images/1.png',18.00,120),
('EST-2','FI-GL-01','金鱼红尾','幸运色','static/images/2.png',19.00,110),
('EST-3','FI-GP-01','孔雀鱼','双色尾巴','static/images/3.png',16.00,80),
('EST-4','FI-GP-01','孔雀鱼小群','缤纷','static/images/4.png',15.00,95),
('EST-5','FI-BT-01','斗鱼单尾','羽毛','static/images/5.png',20.00,70),
('EST-6','FI-BT-01','斗鱼双尾','火焰','static/images/6.png',21.00,60),
('EST-7','K9-LR-01','金毛幼犬','亲子陪伴','static/images/7.png',32.00,25),
('EST-8','K9-LR-01','金毛成犬','温顺','static/images/8.png',36.00,18),
('EST-9','K9-LB-01','拉布拉多','家庭陪伴','static/images/9.jpg',34.00,20),
('EST-10','K9-LB-01','拉布拉多幼犬','活泼','static/images/10.png',35.00,22),
('EST-11','K9-HS-01','哈士奇幼犬','冰眸','static/images/11.png',38.00,15),
('EST-12','K9-HS-01','哈士奇成犬','运动','static/images/12.png',40.00,12),
('EST-13','CT-PO-01','波斯猫','柔顺毛长','static/images/13.png',28.00,30),
('EST-14','CT-MA-01','狸花猫','活力','static/images/14.png',26.00,28),
('EST-15','CT-OR-01','橙猫','亲民','static/images/15.png',25.00,26),
('EST-16','BR-CP-01','虎皮鹦鹉','色彩','static/images/16.png',15.00,35),
('EST-17','BR-GB-01','金丝雀','自然之声','static/images/17.png',14.00,40),
('EST-18','SM-GP-01','荷兰猪','亲子互动','static/images/18.png',22.00,25),
('EST-19','SM-RB-01','荷兰兔','温暖','static/images/19.png',26.00,18),
('EST-20','ACCESS-01','智能猫砂盆','自动清洁','static/images/20.png',320.00,20),
('EST-21','ACCESS-02','狗粮储藏桶','密封防潮','static/images/21.png',68.00,16);

INSERT INTO account(username, password_hash, email, phone, address1, address2)
VALUES ('j2ee', SHA2('j2ee', 256), 'j2ee@example.com', '13800000000', 'Address Line 1', 'Address Line 2');
