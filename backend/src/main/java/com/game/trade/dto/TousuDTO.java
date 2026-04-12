package com.game.trade.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class TousuDTO {
 @NotNull(message = "订单ID不能为空")
 private Integer shangpinOrderId;
 @NotBlank(message = "投诉标题不能为空")
 private String tousuName;
 @NotNull(message = "投诉类型不能为空")
 private Integer tousuTypes;
 @NotBlank(message = "投诉内容不能为空")
 private String tousuContent;
}
