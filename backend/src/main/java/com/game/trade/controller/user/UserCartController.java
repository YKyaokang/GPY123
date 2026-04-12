package com.game.trade.controller.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.dto.CartAddDTO;
import com.game.trade.entity.Cart;
import com.game.trade.mapper.CartMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

import static com.game.trade.common.SessionConst.LOGIN_ID;

@RestController
@RequestMapping("/api/user/cart")
@RequiredArgsConstructor
public class UserCartController {

 private final CartMapper cartMapper;

 @PostMapping("/add")
 public ApiResponse<Void> add(@Validated @RequestBody CartAddDTO dto, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 Cart cart = new Cart();
 cart.setYonghuId(yonghuId);
 cart.setShangpinId(dto.getShangpinId());
 cart.setBuyNumber(dto.getBuyNumber());
 cartMapper.insert(cart);
 return ApiResponse.success();
 }

 @PutMapping("/update")
 public ApiResponse<Void> update(@RequestBody Cart cart, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 cart.setYonghuId(yonghuId);
 cartMapper.updateById(cart);
 return ApiResponse.success();
 }

 @DeleteMapping("/delete/{id}")
 public ApiResponse<Void> delete(@PathVariable Integer id, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 cartMapper.delete(new LambdaQueryWrapper<Cart>().eq(Cart::getId, id).eq(Cart::getYonghuId, yonghuId));
 return ApiResponse.success();
 }

 @GetMapping("/my")
 public ApiResponse<List<Cart>> my(HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 return ApiResponse.success(cartMapper.selectList(new LambdaQueryWrapper<Cart>().eq(Cart::getYonghuId, yonghuId).orderByDesc(Cart::getId)));
 }
}
