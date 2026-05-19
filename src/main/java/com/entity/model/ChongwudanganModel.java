package com.entity.model;

import com.entity.ChongwudanganEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

public class ChongwudanganModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	private String chongwumingcheng;
		
	private String chongwuleixing;
		
	private String xingbie;
		
	private String nianling;
		
	private String zhonglei;
		
	private String tuzhong;
		
	private String tizhong;
		
	private String yonghuzhanghao;
		
	private String lianxidianhua;
		
	private String tupian;
		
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
				
	
	 
	public void setXingbie(String xingbie) {
		this.xingbie = xingbie;
	}
	
	public String getXingbie() {
		return xingbie;
	}
				
	
	 
	public void setNianling(String nianling) {
		this.nianling = nianling;
	}
	
	public String getNianling() {
		return nianling;
	}
				
	
	 
	public void setZhonglei(String zhonglei) {
		this.zhonglei = zhonglei;
	}
	
	public String getZhonglei() {
		return zhonglei;
	}
				
	
	 
	public void setTuzhong(String tuzhong) {
		this.tuzhong = tuzhong;
	}
	
	public String getTuzhong() {
		return tuzhong;
	}
				
	
	 
	public void setTizhong(String tizhong) {
		this.tizhong = tizhong;
	}
	
	public String getTizhong() {
		return tizhong;
	}
				
	
	 
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
				
	
	 
	public void setLianxidianhua(String lianxidianhua) {
		this.lianxidianhua = lianxidianhua;
	}
	
	public String getLianxidianhua() {
		return lianxidianhua;
	}
				
	
	 
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	
	public String getTupian() {
		return tupian;
	}
				
	
	 
	public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
	}
	
	public String getBeizhu() {
		return beizhu;
	}
			
}
