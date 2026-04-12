package com.game.trade.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.common.BizException;
import com.game.trade.entity.ShangpinCommentback;
import com.game.trade.mapper.ShangpinCommentbackMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/comment")
@RequiredArgsConstructor
public class AdminCommentController {

 private final ShangpinCommentbackMapper commentbackMapper;

 @GetMapping("/list")
 public ApiResponse<List<ShangpinCommentback>> list() {
 return ApiResponse.success(commentbackMapper.selectList(new LambdaQueryWrapper<ShangpinCommentback>().orderByDesc(ShangpinCommentback::getId)));
 }

 @DeleteMapping("/delete/{id}")
 public ApiResponse<Void> delete(@PathVariable Integer id) {
 commentbackMapper.deleteById(id);
 return ApiResponse.success();
 }

 @PostMapping("/reply/{id}")
 public ApiResponse<Void> reply(@PathVariable Integer id, @RequestParam String replyText) {
 ShangpinCommentback comment = commentbackMapper.selectById(id);
 if (comment == null) {
 throw new BizException("评价不存在");
 }
 comment.setReplyText(replyText);
 commentbackMapper.updateById(comment);
 return ApiResponse.success();
 }
}
