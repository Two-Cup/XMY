package com.dao;

import com.entity.DiscussliulangmaoxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussliulangmaoxinxiVO;
import com.entity.view.DiscussliulangmaoxinxiView;


/**
 * 宠物信息评论表
 * 
 * @author 
 * @email 
 * @date 2030-02-07 10:59:57
 */
public interface DiscussliulangmaoxinxiDao extends BaseMapper<DiscussliulangmaoxinxiEntity> {
	
	List<DiscussliulangmaoxinxiVO> selectListVO(@Param("ew") Wrapper<DiscussliulangmaoxinxiEntity> wrapper);
	
	DiscussliulangmaoxinxiVO selectVO(@Param("ew") Wrapper<DiscussliulangmaoxinxiEntity> wrapper);
	
	List<DiscussliulangmaoxinxiView> selectListView(@Param("ew") Wrapper<DiscussliulangmaoxinxiEntity> wrapper);

	List<DiscussliulangmaoxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussliulangmaoxinxiEntity> wrapper);

	
	DiscussliulangmaoxinxiView selectView(@Param("ew") Wrapper<DiscussliulangmaoxinxiEntity> wrapper);
	

}
