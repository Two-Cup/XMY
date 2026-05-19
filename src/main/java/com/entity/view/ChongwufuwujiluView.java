package com.entity.view;

import com.entity.ChongwufuwujiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

@TableName("chongwufuwujilu")
public class ChongwufuwujiluView  extends ChongwufuwujiluEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ChongwufuwujiluView(){
	}
 
 	public ChongwufuwujiluView(ChongwufuwujiluEntity chongwufuwujiluEntity){
 	try {
			BeanUtils.copyProperties(this, chongwufuwujiluEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
 		
	}


}
