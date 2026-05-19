package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChongwudanganEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChongwudanganVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChongwudanganView;


public interface ChongwudanganService extends IService<ChongwudanganEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChongwudanganVO> selectListVO(Wrapper<ChongwudanganEntity> wrapper);
   	
   	ChongwudanganVO selectVO(@Param("ew") Wrapper<ChongwudanganEntity> wrapper);
   	
   	List<ChongwudanganView> selectListView(Wrapper<ChongwudanganEntity> wrapper);
   	
   	ChongwudanganView selectView(@Param("ew") Wrapper<ChongwudanganEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChongwudanganEntity> wrapper);

   	

}
