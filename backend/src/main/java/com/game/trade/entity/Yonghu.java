package com.game.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("yonghu")
public class Yonghu {
 @TableId(type = IdType.AUTO)
 private Integer id;
 private String username;
 private String password;
 private String yonghuName;
 private String yonghuPhone;
 private String yonghuIdNumber;
 private String yonghuPhoto;
 private Integer sexTypes;
 private String yonghuEmail;
 private BigDecimal newMoney;
 private BigDecimal yonghuSumJifen;
 private BigDecimal yonghuNewJifen;
 private Integer huiyuandengjiTypes;
 private Integer yonghuTypes;
 private LocalDateTime createTime;
}
