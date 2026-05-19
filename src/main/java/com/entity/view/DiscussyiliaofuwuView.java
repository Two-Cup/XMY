package com.entity.view;

import com.entity.DiscussyiliaofuwuEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 医疗服务评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-02-07 10:59:57
 */
@TableName("discussyiliaofuwu")
public class DiscussyiliaofuwuView  extends DiscussyiliaofuwuEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussyiliaofuwuView(){
	}
 
 	public DiscussyiliaofuwuView(DiscussyiliaofuwuEntity discussyiliaofuwuEntity){
 	try {
			BeanUtils.copyProperties(this, discussyiliaofuwuEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
