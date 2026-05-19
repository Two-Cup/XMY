package com.dao;

import com.entity.YiliaoyuyueEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YiliaoyuyueVO;
import com.entity.view.YiliaoyuyueView;


/**
 * 医疗预约
 * 
 * @author 
 * @email 
 * @date 2030-02-07 10:59:56
 */
public interface YiliaoyuyueDao extends BaseMapper<YiliaoyuyueEntity> {
	
	List<YiliaoyuyueVO> selectListVO(@Param("ew") Wrapper<YiliaoyuyueEntity> wrapper);
	
	YiliaoyuyueVO selectVO(@Param("ew") Wrapper<YiliaoyuyueEntity> wrapper);
	
	List<YiliaoyuyueView> selectListView(@Param("ew") Wrapper<YiliaoyuyueEntity> wrapper);

	List<YiliaoyuyueView> selectListView(Pagination page,@Param("ew") Wrapper<YiliaoyuyueEntity> wrapper);

	
	YiliaoyuyueView selectView(@Param("ew") Wrapper<YiliaoyuyueEntity> wrapper);
	

}
