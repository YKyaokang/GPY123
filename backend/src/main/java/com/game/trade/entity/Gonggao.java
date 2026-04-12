package com.game.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("gonggao")
public class Gonggao {
 @TableId(type = IdType.AUTO)
 private Integer id;
 private String gonggaoName;
 private String gonggaoPhoto;
 private Integer gonggaoTypes;
 private LocalDateTime insertTime;
 private String gonggaoContent;
 private LocalDateTime createTime;
}
