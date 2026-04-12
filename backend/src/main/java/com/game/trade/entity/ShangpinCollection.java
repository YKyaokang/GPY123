package com.game.trade.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("shangpin_collection")
public class ShangpinCollection {
 @TableId(type = IdType.AUTO)
 private Integer id;
 private Integer shangpinId;
 private Integer yonghuId;
 private Integer shangpinCollectionTypes;
 private LocalDateTime insertTime;
 private LocalDateTime createTime;
}
