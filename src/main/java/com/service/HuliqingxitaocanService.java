package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.HuliqingxitaocanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.HuliqingxitaocanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.HuliqingxitaocanView;


/**
 * 宠物服务项目
 *
 * @author 
 * @email 
 * @date 2030-02-07 10:59:55
 */
public interface HuliqingxitaocanService extends IService<HuliqingxitaocanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuliqingxitaocanVO> selectListVO(Wrapper<HuliqingxitaocanEntity> wrapper);
   	
   	HuliqingxitaocanVO selectVO(@Param("ew") Wrapper<HuliqingxitaocanEntity> wrapper);
   	
   	List<HuliqingxitaocanView> selectListView(Wrapper<HuliqingxitaocanEntity> wrapper);
   	
   	HuliqingxitaocanView selectView(@Param("ew") Wrapper<HuliqingxitaocanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HuliqingxitaocanEntity> wrapper);

   	

}

