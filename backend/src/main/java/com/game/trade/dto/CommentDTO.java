package com.game.trade.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class CommentDTO {
 @NotNull(message = "商品ID不能为空")
 private Integer shangpinId;
 @NotBlank(message = "评价内容不能为空")
 private String shangpinCommentbackText;
}
