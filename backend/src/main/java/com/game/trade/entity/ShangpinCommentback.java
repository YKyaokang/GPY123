package com.game.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("shangpin_commentback")
public class ShangpinCommentback {
 @TableId(type = IdType.AUTO)
 private Integer id;
 private Integer shangpinId;
 private Integer yonghuId;
 private String shangpinCommentbackText;
 private LocalDateTime insertTime;
 private String replyText;
 private LocalDateTime updateTime;
 private LocalDateTime createTime;
}
