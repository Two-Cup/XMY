package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscusshuliqingxitaocanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscusshuliqingxitaocanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscusshuliqingxitaocanView;


/**
 * 宠物服务项目评论表
 *
 * @author 
 * @email 
 * @date 2030-02-07 10:59:57
 */
public interface DiscusshuliqingxitaocanService extends IService<DiscusshuliqingxitaocanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusshuliqingxitaocanVO> selectListVO(Wrapper<DiscusshuliqingxitaocanEntity> wrapper);
   	
   	DiscusshuliqingxitaocanVO selectVO(@Param("ew") Wrapper<DiscusshuliqingxitaocanEntity> wrapper);
   	
   	List<DiscusshuliqingxitaocanView> selectListView(Wrapper<DiscusshuliqingxitaocanEntity> wrapper);
   	
   	DiscusshuliqingxitaocanView selectView(@Param("ew") Wrapper<DiscusshuliqingxitaocanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusshuliqingxitaocanEntity> wrapper);

   	

}

