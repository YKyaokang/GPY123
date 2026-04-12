package com.game.trade.dto;

import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Data
public class CartAddDTO {
 @NotNull(message = "商品ID不能为空")
 private Integer shangpinId;
 @NotNull(message = "数量不能为空")
 @Min(value = 1, message = "数量至少1")
 private Integer buyNumber;
}
