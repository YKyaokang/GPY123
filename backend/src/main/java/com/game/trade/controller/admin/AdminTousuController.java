package com.game.trade.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.entity.Tousu;
import com.game.trade.mapper.TousuMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/tousu")
@RequiredArgsConstructor
public class AdminTousuController {

 private final TousuMapper tousuMapper;

 @GetMapping("/list")
 public ApiResponse<List<Tousu>> list() {
 return ApiResponse.success(tousuMapper.selectList(new LambdaQueryWrapper<Tousu>().orderByDesc(Tousu::getId)));
 }

 @PutMapping("/update")
 public ApiResponse<Void> update(@RequestBody Tousu tousu) {
 tousuMapper.updateById(tousu);
 return ApiResponse.success();
 }

 @DeleteMapping("/delete/{id}")
 public ApiResponse<Void> delete(@PathVariable Integer id) {
 tousuMapper.deleteById(id);
 return ApiResponse.success();
 }
}
