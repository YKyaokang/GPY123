package com.game.trade.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.game.trade.common.BizException;
import com.game.trade.entity.Users;
import com.game.trade.entity.Yonghu;
import com.game.trade.mapper.UsersMapper;
import com.game.trade.mapper.YonghuMapper;
import com.game.trade.service.AuthService;
import com.game.trade.util.Md5Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

 private final UsersMapper usersMapper;
 private final YonghuMapper yonghuMapper;

 @Override
 public Users adminLogin(String username, String password) {
 Users user = usersMapper.selectOne(new LambdaQueryWrapper<Users>().eq(Users::getUsername, username));
 if (user == null || !user.getPassword().equals(Md5Util.md5(password))) {
 throw new BizException("管理员账号或密码错误");
 }
 return user;
 }

 @Override
 public Yonghu userLogin(String username, String password) {
 Yonghu yonghu = yonghuMapper.selectOne(new LambdaQueryWrapper<Yonghu>().eq(Yonghu::getUsername, username));
 if (yonghu == null || !yonghu.getPassword().equals(Md5Util.md5(password))) {
 throw new BizException("用户账号或密码错误");
 }
 return yonghu;
 }
}
