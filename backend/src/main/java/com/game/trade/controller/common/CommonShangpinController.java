package com.game.trade.controller.common;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.entity.Shangpin;
import com.game.trade.mapper.ShangpinMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/common/shangpin")
@RequiredArgsConstructor
public class CommonShangpinController {

 private final ShangpinMapper shangpinMapper;

 @GetMapping("/list")
 public ApiResponse<List<Shangpin>> list(@RequestParam(required = false) String name) {
 LambdaQueryWrapper<Shangpin> qw = new LambdaQueryWrapper<>();
 qw.eq(Shangpin::getShangpinDelete, 0)
 .eq(Shangpin::getShangxiaTypes, 1);
 if (name != null && !name.trim().isEmpty()) {
 qw.like(Shangpin::getShangpinName, name.trim());
 }
 qw.orderByDesc(Shangpin::getId);
 return ApiResponse.success(shangpinMapper.selectList(qw));
 }

 @GetMapping("/{id}")
 public ApiResponse<Shangpin> detail(@PathVariable Integer id) {
 Shangpin shangpin = shangpinMapper.selectById(id);
 if (shangpin != null) {
 int clickNum = shangpin.getShangpinClicknum() == null ? 0 : shangpin.getShangpinClicknum();
 shangpin.setShangpinClicknum(clickNum + 1);
 shangpinMapper.updateById(shangpin);
 }
 return ApiResponse.success(shangpin);
 }
}
