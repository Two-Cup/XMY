package com.entity.vo;

import com.entity.ChongwufuwujiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

public class ChongwufuwujiluVO  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	private String chongwumingcheng;
		
	private String chongwuleixing;
		
	private String fuwuleixing;
		
	private String fuwuneirong;
		
	private String yonghuzhanghao;
		
	private String shangjiazhanghao;
		
	private String lianxidianhua;
		
	private String fuwushijian;
		
	private String beizhu;
				
	
	 
	public void setChongwumingcheng(String chongwumingcheng) {
		this.chongwumingcheng = chongwumingcheng;
	}
	
	public String getChongwumingcheng() {
		return chongwumingcheng;
	}
				
	
	 
	public void setChongwuleixing(String chongwuleixing) {
		this.chongwuleixing = chongwuleixing;
	}
	
	public String getChongwuleixing() {
		return chongwuleixing;
	}
				
	
	 
	public void setFuwuleixing(String fuwuleixing) {
		this.fuwuleixing = fuwuleixing;
	}
	
	public String getFuwuleixing() {
		return fuwuleixing;
	}
				
	
	 
	public void setFuwuneirong(String fuwuneirong) {
		this.fuwuneirong = fuwuneirong;
	}
	
	public String getFuwuneirong() {
		return fuwuneirong;
	}
				
	
	 
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
				
	
	 
	public void setShangjiazhanghao(String shangjiazhanghao) {
		this.shangjiazhanghao = shangjiazhanghao;
	}
	
	public String getShangjiazhanghao() {
		return shangjiazhanghao;
	}
				
	
	 
	public void setLianxidianhua(String lianxidianhua) {
		this.lianxidianhua = lianxidianhua;
	}
	
	public String getLianxidianhua() {
		return lianxidianhua;
	}
				
	
	 
	public void setFuwushijian(String fuwushijian) {
		this.fuwushijian = fuwushijian;
	}
	
	public String getFuwushijian() {
		return fuwushijian;
	}
				
	
	 
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}
	
	public String getBeizhu() {
		return beizhu;
	}
			
}
