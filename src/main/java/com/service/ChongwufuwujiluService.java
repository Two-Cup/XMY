package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChongwufuwujiluEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChongwufuwujiluVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChongwufuwujiluView;


public interface ChongwufuwujiluService extends IService<ChongwufuwujiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChongwufuwujiluVO> selectListVO(Wrapper<ChongwufuwujiluEntity> wrapper);
   	
   	ChongwufuwujiluVO selectVO(@Param("ew") Wrapper<ChongwufuwujiluEntity> wrapper);
   	
   	List<ChongwufuwujiluView> selectListView(Wrapper<ChongwufuwujiluEntity> wrapper);
   	
   	ChongwufuwujiluView selectView(@Param("ew") Wrapper<ChongwufuwujiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChongwufuwujiluEntity> wrapper);

   	

}
