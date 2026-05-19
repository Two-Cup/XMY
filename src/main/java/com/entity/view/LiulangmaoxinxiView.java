package com.entity.view;

import com.entity.LiulangmaoxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 宠物信息
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-02-07 10:59:56
 */
@TableName("liulangmaoxinxi")
public class LiulangmaoxinxiView  extends LiulangmaoxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public LiulangmaoxinxiView(){
	}
 
 	public LiulangmaoxinxiView(LiulangmaoxinxiEntity liulangmaoxinxiEntity){
 	try {
			BeanUtils.copyProperties(this, liulangmaoxinxiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
