package com.game.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("tousu")
public class Tousu {
 @TableId(type = IdType.AUTO)
 private Integer id;
 private Integer yonghuId;
 private Integer shangpinOrderId;
 private String tousuUuidNumber;
 private String tousuName;
 private Integer tousuTypes;
 private String tousuContent;
 private LocalDateTime insertTime;
 private Integer chuliTypes;
 private String chuliContent;
 private LocalDateTime updateTime;
 private LocalDateTime createTime;
}
