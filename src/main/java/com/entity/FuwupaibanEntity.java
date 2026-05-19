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


@TableName("fuwupaiban")
public class FuwupaibanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public FuwupaibanEntity() {
		
	}
	
	public FuwupaibanEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	
    @TableId
	private Long id;
					
	private String paibianriqi;
					
	private String xingqi;
					
	private String shangban;
					
	private String xiaban;
					
	private String shangjiazhanghao;
					
	private String lianxidianhua;
					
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
