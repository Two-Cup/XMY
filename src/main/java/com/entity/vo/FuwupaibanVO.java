package com.entity.vo;

import com.entity.FuwupaibanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

public class FuwupaibanVO  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	private String paibianriqi;
		
	private String xingqi;
		
	private String shangban;
		
	private String xiaban;
		
	private String shangjiazhanghao;
		
	private String lianxidianhua;
		
	private String beizhu;
				
	
	 
	public void setPaibianriqi(String paibianriqi) {
		this.paibianriqi = paibianriqi;
	}
	
	public String getPaibianriqi() {
		return paibianriqi;
	}
				
	
	 
	public void setXingqi(String xingqi) {
		this.xingqi = xingqi;
	}
	
	public String getXingqi() {
		return xingqi;
	}
				
	
	 
	public void setShangban(String shangban) {
		this.shangban = shangban;
	}
	
	public String getShangban() {
		return shangban;
	}
				
	
	 
	public void setXiaban(String xiaban) {
		this.xiaban = xiaban;
	}
	
	public String getXiaban() {
		return xiaban;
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
				
	
	 
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}
	
	public String getBeizhu() {
		return beizhu;
	}
			
}
