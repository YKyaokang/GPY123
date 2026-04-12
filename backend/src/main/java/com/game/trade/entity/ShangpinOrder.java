package com.game.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("shangpin_order")
public class ShangpinOrder {
 @TableId(type = IdType.AUTO)
 private Integer id;
 private String shangpinOrderUuidNumber;
 private Integer shangpinId;
 private Integer yonghuId;
 private Integer buyNumber;
 private BigDecimal shangpinOrderTruePrice;
 private String shangpinOrderCourierName;
 private String shangpinOrderCourierNumber;
 private Integer shangpinOrderTypes;
 private Integer shangpinOrderPaymentTypes;
 private LocalDateTime insertTime;
 private LocalDateTime createTime;
}
