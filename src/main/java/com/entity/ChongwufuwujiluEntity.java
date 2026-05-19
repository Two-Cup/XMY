package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


@TableName("chongwufuwujilu")
public class ChongwufuwujiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ChongwufuwujiluEntity() {
		
	}
	
	public ChongwufuwujiluEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	
    @TableId
	private Long id;
					
	private String chongwumingcheng;
					
	private String chongwuleixing;
					
	private String fuwuleixing;
					
	private String fuwuneirong;
					
	private String yonghuzhanghao;
					
	private String shangjiazhanghao;
					
	private String lianxidianhua;
					
	private String fuwushijian;
					
	private String beizhu;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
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
