package com.game.trade.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.common.BizException;
import com.game.trade.entity.Shangpin;
import com.game.trade.mapper.ShangpinMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/shangpin")
@RequiredArgsConstructor
public class AdminShangpinController {

 private final ShangpinMapper shangpinMapper;

 @GetMapping("/list")
 public ApiResponse<List<Shangpin>> list(@RequestParam(required = false) String name) {
 LambdaQueryWrapper<Shangpin> qw = new LambdaQueryWrapper<>();
 if (name != null && !name.trim().isEmpty()) {
 qw.like(Shangpin::getShangpinName, name.trim());
 }
 qw.orderByDesc(Shangpin::getId);
 return ApiResponse.success(shangpinMapper.selectList(qw));
 }

 @PostMapping("/save")
 public ApiResponse<Void> save(@RequestBody Shangpin shangpin) {
 shangpinMapper.insert(shangpin);
 return ApiResponse.success();
 }

 @PutMapping("/update")
 public ApiResponse<Void> update(@RequestBody Shangpin shangpin) {
 if (shangpin.getId() == null) {
 throw new BizException("id不能为空");
 }
 shangpinMapper.updateById(shangpin);
 return ApiResponse.success();
 }

 @DeleteMapping("/delete/{id}")
 public ApiResponse<Void> delete(@PathVariable Integer id) {
 shangpinMapper.deleteById(id);
 return ApiResponse.success();
 }

 @PostMapping("/updown/{id}")
 public ApiResponse<Void> updown(@PathVariable Integer id, @RequestParam Integer shangxiaTypes) {
 Shangpin shangpin = shangpinMapper.selectById(id);
 if (shangpin == null) {
 throw new BizException("商品不存在");
 }
 shangpin.setShangxiaTypes(shangxiaTypes);
 shangpinMapper.updateById(shangpin);
 return ApiResponse.success();
 }

 @PostMapping("/stock/add/{id}")
 public ApiResponse<Void> addStock(@PathVariable Integer id, @RequestParam Integer num) {
 Shangpin shangpin = shangpinMapper.selectById(id);
 if (shangpin == null) {
 throw new BizException("商品不存在");
 }
 int current = shangpin.getShangpinKucunNumber() == null ? 0 : shangpin.getShangpinKucunNumber();
 shangpin.setShangpinKucunNumber(current + num);
 shangpinMapper.updateById(shangpin);
 return ApiResponse.success();
 }

 @PostMapping("/stock/sub/{id}")
 public ApiResponse<Void> subStock(@PathVariable Integer id, @RequestParam Integer num) {
 Shangpin shangpin = shangpinMapper.selectById(id);
 if (shangpin == null) {
 throw new BizException("商品不存在");
 }
 int current = shangpin.getShangpinKucunNumber() == null ? 0 : shangpin.getShangpinKucunNumber();
 if (current < num) {
 throw new BizException("库存不足");
 }
 shangpin.setShangpinKucunNumber(current - num);
 shangpinMapper.updateById(shangpin);
 return ApiResponse.success();
 }
}
