package com.game.trade.controller.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.entity.ShangpinCollection;
import com.game.trade.mapper.ShangpinCollectionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

import static com.game.trade.common.SessionConst.LOGIN_ID;

@RestController
@RequestMapping("/api/user/collection")
@RequiredArgsConstructor
public class UserCollectionController {

 private final ShangpinCollectionMapper collectionMapper;

 @PostMapping("/add")
 public ApiResponse<Void> add(@RequestParam Integer shangpinId, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 ShangpinCollection collection = new ShangpinCollection();
 collection.setShangpinId(shangpinId);
 collection.setYonghuId(yonghuId);
 collection.setShangpinCollectionTypes(1);
 collectionMapper.insert(collection);
 return ApiResponse.success();
 }

 @DeleteMapping("/cancel/{id}")
 public ApiResponse<Void> cancel(@PathVariable Integer id, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 collectionMapper.delete(new LambdaQueryWrapper<ShangpinCollection>()
 .eq(ShangpinCollection::getId, id)
 .eq(ShangpinCollection::getYonghuId, yonghuId));
 return ApiResponse.success();
 }

 @GetMapping("/my")
 public ApiResponse<List<ShangpinCollection>> my(HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 return ApiResponse.success(collectionMapper.selectList(new LambdaQueryWrapper<ShangpinCollection>()
 .eq(ShangpinCollection::getYonghuId, yonghuId)
 .orderByDesc(ShangpinCollection::getId)));
 }
}
