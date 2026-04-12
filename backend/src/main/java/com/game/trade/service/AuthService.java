package com.game.trade.service;

import com.game.trade.entity.Users;
import com.game.trade.entity.Yonghu;

public interface AuthService {
 Users adminLogin(String username, String password);
 Yonghu userLogin(String username, String password);
}
