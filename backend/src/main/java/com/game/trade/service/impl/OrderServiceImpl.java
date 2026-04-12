package com.game.trade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.BizException;
import com.game.trade.entity.Cart;
import com.game.trade.entity.Shangpin;
import com.game.trade.entity.ShangpinOrder;
import com.game.trade.mapper.CartMapper;
import com.game.trade.mapper.ShangpinMapper;
import com.game.trade.mapper.ShangpinOrderMapper;
import com.game.trade.service.OrderService;
import com.game.trade.util.NumberUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

 private final ShangpinMapper shangpinMapper;
 private final ShangpinOrderMapper shangpinOrderMapper;
 private final CartMapper cartMapper;

 @Override
 @Transactional(rollbackFor = Exception.class)
 public ShangpinOrder createOrder(Integer yonghuId, Integer shangpinId, Integer buyNumber, Integer paymentType) {
 Shangpin shangpin = shangpinMapper.selectById(shangpinId);
 if (shangpin == null || (shangpin.getShangpinDelete() != null && shangpin.getShangpinDelete() ==1)) {
 throw new BizException("商品不存在");
 }
 if (shangpin.getShangpinKucunNumber() == null || shangpin.getShangpinKucunNumber() < buyNumber) {
 throw new BizException("库存不足");
 }
 shangpin.setShangpinKucunNumber(shangpin.getShangpinKucunNumber() - buyNumber);
 shangpinMapper.updateById(shangpin);

 ShangpinOrder order = new ShangpinOrder();
 order.setShangpinOrderUuidNumber(NumberUtil.orderNo());
 order.setShangpinId(shangpinId);
 order.setYonghuId(yonghuId);
 order.setBuyNumber(buyNumber);
 BigDecimal price = shangpin.getShangpinNewMoney() == null ? BigDecimal.ZERO : shangpin.getShangpinNewMoney();
 order.setShangpinOrderTruePrice(price.multiply(BigDecimal.valueOf(buyNumber)));
 order.setShangpinOrderTypes(1);
 order.setShangpinOrderPaymentTypes(paymentType);
 shangpinOrderMapper.insert(order);
 return order;
 }

 @Override
 @Transactional(rollbackFor = Exception.class)
 public List<ShangpinOrder> createOrderFromCart(Integer yonghuId, Integer paymentType) {
 List<Cart> carts = cartMapper.selectList(new LambdaQueryWrapper<Cart>().eq(Cart::getYonghuId, yonghuId));
 if (carts.isEmpty()) {
 throw new BizException("购物车为空");
 }
 List<ShangpinOrder> orders = new ArrayList<>();
 for (Cart cart : carts) {
 ShangpinOrder order = createOrder(yonghuId, cart.getShangpinId(), cart.getBuyNumber(), paymentType);
 orders.add(order);
 cartMapper.deleteById(cart.getId());
 }
 return orders;
 }
}
