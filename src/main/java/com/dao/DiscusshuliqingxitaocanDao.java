package com.dao;

import com.entity.DiscusshuliqingxitaocanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscusshuliqingxitaocanVO;
import com.entity.view.DiscusshuliqingxitaocanView;


/**
 * 宠物服务项目评论表
 * 
 * @author 
 * @email 
 * @date 2030-02-07 10:59:57
 */
public interface DiscusshuliqingxitaocanDao extends BaseMapper<DiscusshuliqingxitaocanEntity> {
	
	List<DiscusshuliqingxitaocanVO> selectListVO(@Param("ew") Wrapper<DiscusshuliqingxitaocanEntity> wrapper);
	
	DiscusshuliqingxitaocanVO selectVO(@Param("ew") Wrapper<DiscusshuliqingxitaocanEntity> wrapper);
	
	List<DiscusshuliqingxitaocanView> selectListView(@Param("ew") Wrapper<DiscusshuliqingxitaocanEntity> wrapper);

	List<DiscusshuliqingxitaocanView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusshuliqingxitaocanEntity> wrapper);

	
	DiscusshuliqingxitaocanView selectView(@Param("ew") Wrapper<DiscusshuliqingxitaocanEntity> wrapper);
	

}
