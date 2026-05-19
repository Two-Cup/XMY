package com.dao;

import com.entity.LiulangmaoxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.LiulangmaoxinxiVO;
import com.entity.view.LiulangmaoxinxiView;


/**
 * 宠物信息
 * 
 * @author 
 * @email 
 * @date 2030-02-07 10:59:56
 */
public interface LiulangmaoxinxiDao extends BaseMapper<LiulangmaoxinxiEntity> {
	
	List<LiulangmaoxinxiVO> selectListVO(@Param("ew") Wrapper<LiulangmaoxinxiEntity> wrapper);
	
	LiulangmaoxinxiVO selectVO(@Param("ew") Wrapper<LiulangmaoxinxiEntity> wrapper);
	
	List<LiulangmaoxinxiView> selectListView(@Param("ew") Wrapper<LiulangmaoxinxiEntity> wrapper);

	List<LiulangmaoxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<LiulangmaoxinxiEntity> wrapper);

	
	LiulangmaoxinxiView selectView(@Param("ew") Wrapper<LiulangmaoxinxiEntity> wrapper);
	

}
