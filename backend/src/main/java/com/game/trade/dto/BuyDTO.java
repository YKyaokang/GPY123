package com.game.trade.dto;

import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Data
public class BuyDTO {
 @NotNull(message = "商品ID不能为空")
 private Integer shangpinId;
 @NotNull(message = "购买数量不能为空")
 @Min(value = 1, message = "购买数量至少1")
 private Integer buyNumber;
 @NotNull(message = "支付类型不能为空")
 private Integer paymentType;
}
