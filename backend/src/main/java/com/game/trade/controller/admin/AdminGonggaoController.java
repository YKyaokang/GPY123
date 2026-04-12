package com.game.trade.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.entity.Gonggao;
import com.game.trade.mapper.GonggaoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/gonggao")
@RequiredArgsConstructor
public class AdminGonggaoController {

 private final GonggaoMapper gonggaoMapper;

 @GetMapping("/list")
 public ApiResponse<List<Gonggao>> list() {
 return ApiResponse.success(gonggaoMapper.selectList(new LambdaQueryWrapper<Gonggao>().orderByDesc(Gonggao::getId)));
 }

 @PostMapping("/save")
 public ApiResponse<Void> save(@RequestBody Gonggao gonggao) {
 gonggaoMapper.insert(gonggao);
 return ApiResponse.success();
 }

 @PutMapping("/update")
 public ApiResponse<Void> update(@RequestBody Gonggao gonggao) {
 gonggaoMapper.updateById(gonggao);
 return ApiResponse.success();
 }

 @DeleteMapping("/delete/{id}")
 public ApiResponse<Void> delete(@PathVariable Integer id) {
 gonggaoMapper.deleteById(id);
 return ApiResponse.success();
 }
}
