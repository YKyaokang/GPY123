package com.game.trade.service;

import com.game.trade.entity.ShangpinOrder;

import java.util.List;

public interface OrderService {
 ShangpinOrder createOrder(Integer yonghuId, Integer shangpinId, Integer buyNumber, Integer paymentType);
 List<ShangpinOrder> createOrderFromCart(Integer yonghuId, Integer paymentType);
}
