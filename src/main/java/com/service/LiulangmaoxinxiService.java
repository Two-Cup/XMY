package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.LiulangmaoxinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.LiulangmaoxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.LiulangmaoxinxiView;


/**
 * 宠物信息
 *
 * @author 
 * @email 
 * @date 2030-02-07 10:59:56
 */
public interface LiulangmaoxinxiService extends IService<LiulangmaoxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LiulangmaoxinxiVO> selectListVO(Wrapper<LiulangmaoxinxiEntity> wrapper);
   	
   	LiulangmaoxinxiVO selectVO(@Param("ew") Wrapper<LiulangmaoxinxiEntity> wrapper);
   	
   	List<LiulangmaoxinxiView> selectListView(Wrapper<LiulangmaoxinxiEntity> wrapper);
   	
   	LiulangmaoxinxiView selectView(@Param("ew") Wrapper<LiulangmaoxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<LiulangmaoxinxiEntity> wrapper);

   	

}

