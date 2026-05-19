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


@TableName("chongwudangan")
public class ChongwudanganEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ChongwudanganEntity() {
		
	}
	
	public ChongwudanganEntity(T t) {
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
					
	private String xingbie;
					
	private String nianling;
					
	private String zhonglei;
					
	private String tuzhong;
					
	private String tizhong;
					
	private String yonghuzhanghao;
					
	private String lianxidianhua;
					
	private String tupian;
					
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
