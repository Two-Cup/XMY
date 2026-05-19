package com.dao;

import com.entity.DiscussyiliaofuwuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussyiliaofuwuVO;
import com.entity.view.DiscussyiliaofuwuView;


/**
 * 医疗服务评论表
 * 
 * @author 
 * @email 
 * @date 2030-02-07 10:59:57
 */
public interface DiscussyiliaofuwuDao extends BaseMapper<DiscussyiliaofuwuEntity> {
	
	List<DiscussyiliaofuwuVO> selectListVO(@Param("ew") Wrapper<DiscussyiliaofuwuEntity> wrapper);
	
	DiscussyiliaofuwuVO selectVO(@Param("ew") Wrapper<DiscussyiliaofuwuEntity> wrapper);
	
	List<DiscussyiliaofuwuView> selectListView(@Param("ew") Wrapper<DiscussyiliaofuwuEntity> wrapper);

	List<DiscussyiliaofuwuView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussyiliaofuwuEntity> wrapper);

	
	DiscussyiliaofuwuView selectView(@Param("ew") Wrapper<DiscussyiliaofuwuEntity> wrapper);
	

}
