package com.game.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("shangpin")
public class Shangpin {
 @TableId(type = IdType.AUTO)
 private Integer id;
 private String shangpinName;
 private String shangpinUuidNumber;
 private String shangpinPhoto;
 private Integer shangpinTypes;
 private Integer youxiwanfaTypes;
 private Integer jiaoyileixingTypes;
 private Integer caozuofangshiTypes;
 private Integer remenTypes;
 private Integer shangpinKucunNumber;
 private Integer shangpinPrice;
 private BigDecimal shangpinOldMoney;
 private BigDecimal shangpinNewMoney;
 private Integer shangpinClicknum;
 private String shangpinContent;
 private Integer shangxiaTypes;
 private Integer shangpinDelete;
 private LocalDateTime createTime;
}
