package com.game.trade.controller.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.dto.CommentDTO;
import com.game.trade.entity.ShangpinCommentback;
import com.game.trade.mapper.ShangpinCommentbackMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

import static com.game.trade.common.SessionConst.LOGIN_ID;

@RestController
@RequestMapping("/api/user/comment")
@RequiredArgsConstructor
public class UserCommentController {

 private final ShangpinCommentbackMapper commentbackMapper;

 @PostMapping("/add")
 public ApiResponse<Void> add(@Validated @RequestBody CommentDTO dto, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 ShangpinCommentback comment = new ShangpinCommentback();
 comment.setShangpinId(dto.getShangpinId());
 comment.setYonghuId(yonghuId);
 comment.setShangpinCommentbackText(dto.getShangpinCommentbackText());
 commentbackMapper.insert(comment);
 return ApiResponse.success();
 }

 @GetMapping("/my")
 public ApiResponse<List<ShangpinCommentback>> my(HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 return ApiResponse.success(commentbackMapper.selectList(new LambdaQueryWrapper<ShangpinCommentback>()
 .eq(ShangpinCommentback::getYonghuId, yonghuId)
 .orderByDesc(ShangpinCommentback::getId)));
 }
}
