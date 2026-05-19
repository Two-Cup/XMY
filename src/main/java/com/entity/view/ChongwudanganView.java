package com.entity.view;

import com.entity.ChongwudanganEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

@TableName("chongwudangan")
public class ChongwudanganView  extends ChongwudanganEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ChongwudanganView(){
	}
 
 	public ChongwudanganView(ChongwudanganEntity chongwudanganEntity){
 	try {
			BeanUtils.copyProperties(this, chongwudanganEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
 		
	}


}
