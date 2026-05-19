package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussyiliaofuwuEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussyiliaofuwuVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussyiliaofuwuView;


/**
 * 医疗服务评论表
 *
 * @author 
 * @email 
 * @date 2030-02-07 10:59:57
 */
public interface DiscussyiliaofuwuService extends IService<DiscussyiliaofuwuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussyiliaofuwuVO> selectListVO(Wrapper<DiscussyiliaofuwuEntity> wrapper);
   	
   	DiscussyiliaofuwuVO selectVO(@Param("ew") Wrapper<DiscussyiliaofuwuEntity> wrapper);
   	
   	List<DiscussyiliaofuwuView> selectListView(Wrapper<DiscussyiliaofuwuEntity> wrapper);
   	
   	DiscussyiliaofuwuView selectView(@Param("ew") Wrapper<DiscussyiliaofuwuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussyiliaofuwuEntity> wrapper);

   	

}

