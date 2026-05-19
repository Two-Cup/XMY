package com.entity.view;

import com.entity.FuwupaibanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

@TableName("fuwupaiban")
public class FuwupaibanView  extends FuwupaibanEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public FuwupaibanView(){
	}
 
 	public FuwupaibanView(FuwupaibanEntity fuwupaibanEntity){
 	try {
			BeanUtils.copyProperties(this, fuwupaibanEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
 		
	}


}
