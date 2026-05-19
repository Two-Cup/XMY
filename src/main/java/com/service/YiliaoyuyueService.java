package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YiliaoyuyueEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YiliaoyuyueVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YiliaoyuyueView;


/**
 * 医疗预约
 *
 * @author 
 * @email 
 * @date 2030-02-07 10:59:56
 */
public interface YiliaoyuyueService extends IService<YiliaoyuyueEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YiliaoyuyueVO> selectListVO(Wrapper<YiliaoyuyueEntity> wrapper);
   	
   	YiliaoyuyueVO selectVO(@Param("ew") Wrapper<YiliaoyuyueEntity> wrapper);
   	
   	List<YiliaoyuyueView> selectListView(Wrapper<YiliaoyuyueEntity> wrapper);
   	
   	YiliaoyuyueView selectView(@Param("ew") Wrapper<YiliaoyuyueEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YiliaoyuyueEntity> wrapper);

   	

}

