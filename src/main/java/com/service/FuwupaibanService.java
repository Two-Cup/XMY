package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.FuwupaibanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.FuwupaibanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.FuwupaibanView;


public interface FuwupaibanService extends IService<FuwupaibanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FuwupaibanVO> selectListVO(Wrapper<FuwupaibanEntity> wrapper);
   	
   	FuwupaibanVO selectVO(@Param("ew") Wrapper<FuwupaibanEntity> wrapper);
   	
   	List<FuwupaibanView> selectListView(Wrapper<FuwupaibanEntity> wrapper);
   	
   	FuwupaibanView selectView(@Param("ew") Wrapper<FuwupaibanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<FuwupaibanEntity> wrapper);

   	

}
