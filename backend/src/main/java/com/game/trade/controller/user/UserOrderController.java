package com.game.trade.controller.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.common.BizException;
import com.game.trade.dto.BuyDTO;
import com.game.trade.entity.ShangpinOrder;
import com.game.trade.mapper.ShangpinOrderMapper;
import com.game.trade.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

import static com.game.trade.common.SessionConst.LOGIN_ID;

@RestController
@RequestMapping("/api/user/order")
@RequiredArgsConstructor
public class UserOrderController {

 private final OrderService orderService;
 private final ShangpinOrderMapper orderMapper;

 @PostMapping("/buy")
 public ApiResponse<ShangpinOrder> buy(@Validated @RequestBody BuyDTO dto, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 return ApiResponse.success(orderService.createOrder(yonghuId, dto.getShangpinId(), dto.getBuyNumber(), dto.getPaymentType()));
 }

 @PostMapping("/buy-cart")
 public ApiResponse<List<ShangpinOrder>> buyCart(@RequestParam Integer paymentType, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 return ApiResponse.success(orderService.createOrderFromCart(yonghuId, paymentType));
 }

 @GetMapping("/my")
 public ApiResponse<List<ShangpinOrder>> my(HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 return ApiResponse.success(orderMapper.selectList(new LambdaQueryWrapper<ShangpinOrder>()
 .eq(ShangpinOrder::getYonghuId, yonghuId)
 .orderByDesc(ShangpinOrder::getId)));
 }

 @GetMapping("/detail/{id}")
 public ApiResponse<ShangpinOrder> detail(@PathVariable Integer id, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 ShangpinOrder order = orderMapper.selectOne(new LambdaQueryWrapper<ShangpinOrder>()
 .eq(ShangpinOrder::getId, id)
 .eq(ShangpinOrder::getYonghuId, yonghuId));
 if (order == null) {
 throw new BizException("订单不存在");
 }
 return ApiResponse.success(order);
 }

 @PostMapping("/confirm/{id}")
 public ApiResponse<Void> confirm(@PathVariable Integer id, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 ShangpinOrder order = orderMapper.selectOne(new LambdaQueryWrapper<ShangpinOrder>()
 .eq(ShangpinOrder::getId, id)
 .eq(ShangpinOrder::getYonghuId, yonghuId));
 if (order == null) {
 throw new BizException("订单不存在");
 }
 order.setShangpinOrderTypes(4);
 orderMapper.updateById(order);
 return ApiResponse.success();
 }

 @PostMapping("/refund/{id}")
 public ApiResponse<Void> refund(@PathVariable Integer id, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 ShangpinOrder order = orderMapper.selectOne(new LambdaQueryWrapper<ShangpinOrder>()
 .eq(ShangpinOrder::getId, id)
 .eq(ShangpinOrder::getYonghuId, yonghuId));
 if (order == null) {
 throw new BizException("订单不存在");
 }
 order.setShangpinOrderTypes(5);
 orderMapper.updateById(order);
 return ApiResponse.success();
 }
}
