package com.game.trade.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.common.BizException;
import com.game.trade.entity.ShangpinOrder;
import com.game.trade.mapper.ShangpinOrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/order")
@RequiredArgsConstructor
public class AdminOrderController {

 private final ShangpinOrderMapper orderMapper;

 @GetMapping("/list")
 public ApiResponse<List<ShangpinOrder>> list() {
 return ApiResponse.success(orderMapper.selectList(new LambdaQueryWrapper<ShangpinOrder>().orderByDesc(ShangpinOrder::getId)));
 }

 @GetMapping("/detail/{id}")
 public ApiResponse<ShangpinOrder> detail(@PathVariable Integer id) {
 return ApiResponse.success(orderMapper.selectById(id));
 }

 @DeleteMapping("/delete/{id}")
 public ApiResponse<Void> delete(@PathVariable Integer id) {
 orderMapper.deleteById(id);
 return ApiResponse.success();
 }

 @PostMapping("/deliver/{id}")
 public ApiResponse<Void> deliver(@PathVariable Integer id,
                                  @RequestParam(required = false) String courierName,
                                  @RequestParam(required = false) String courierNumber,
                                  @RequestParam Integer orderType) {
 ShangpinOrder order = orderMapper.selectById(id);
 if (order == null) {
 throw new BizException("订单不存在");
 }
 order.setShangpinOrderCourierName(courierName);
 order.setShangpinOrderCourierNumber(courierNumber);
 order.setShangpinOrderTypes(orderType);
 orderMapper.updateById(order);
 return ApiResponse.success();
 }
}
