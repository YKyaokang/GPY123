package com.game.trade.controller.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.ApiResponse;
import com.game.trade.dto.TousuDTO;
import com.game.trade.entity.Tousu;
import com.game.trade.mapper.TousuMapper;
import com.game.trade.util.NumberUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

import static com.game.trade.common.SessionConst.LOGIN_ID;

@RestController
@RequestMapping("/api/user/tousu")
@RequiredArgsConstructor
public class UserTousuController {

 private final TousuMapper tousuMapper;

 @PostMapping("/add")
 public ApiResponse<Void> add(@Validated @RequestBody TousuDTO dto, HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 Tousu tousu = new Tousu();
 tousu.setYonghuId(yonghuId);
 tousu.setShangpinOrderId(dto.getShangpinOrderId());
 tousu.setTousuUuidNumber(NumberUtil.tousuNo());
 tousu.setTousuName(dto.getTousuName());
 tousu.setTousuTypes(dto.getTousuTypes());
 tousu.setTousuContent(dto.getTousuContent());
 tousu.setChuliTypes(1);
 tousuMapper.insert(tousu);
 return ApiResponse.success();
 }

 @GetMapping("/my")
 public ApiResponse<List<Tousu>> my(HttpSession session) {
 Integer yonghuId = (Integer) session.getAttribute(LOGIN_ID);
 return ApiResponse.success(tousuMapper.selectList(new LambdaQueryWrapper<Tousu>()
 .eq(Tousu::getYonghuId, yonghuId)
 .orderByDesc(Tousu::getId)));
 }
}
