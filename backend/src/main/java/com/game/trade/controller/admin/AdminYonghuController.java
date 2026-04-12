package com.game.trade.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.common.BizException;
import com.game.trade.entity.Yonghu;
import com.game.trade.mapper.YonghuMapper;
import com.game.trade.util.Md5Util;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/yonghu")
@RequiredArgsConstructor
public class AdminYonghuController {

 private final YonghuMapper yonghuMapper;

 @GetMapping("/list")
 public ApiResponse<List<Yonghu>> list() {
 return ApiResponse.success(yonghuMapper.selectList(new LambdaQueryWrapper<Yonghu>().orderByDesc(Yonghu::getId)));
 }

 @PutMapping("/update")
 public ApiResponse<Void> update(@RequestBody Yonghu yonghu) {
 if (yonghu.getId() == null) {
 throw new BizException("id不能为空");
 }
 yonghuMapper.updateById(yonghu);
 return ApiResponse.success();
 }

 @DeleteMapping("/delete/{id}")
 public ApiResponse<Void> delete(@PathVariable Integer id) {
 yonghuMapper.deleteById(id);
 return ApiResponse.success();
 }

 @PostMapping("/reset-password/{id}")
 public ApiResponse<Void> reset(@PathVariable Integer id) {
 Yonghu yonghu = yonghuMapper.selectById(id);
 if (yonghu == null) {
 throw new BizException("用户不存在");
 }
 yonghu.setPassword(Md5Util.md5("123456"));
 yonghuMapper.updateById(yonghu);
 return ApiResponse.success();
 }
}
