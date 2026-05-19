package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussliulangmaoxinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussliulangmaoxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussliulangmaoxinxiView;


/**
 * 宠物信息评论表
 *
 * @author 
 * @email 
 * @date 2030-02-07 10:59:57
 */
public interface DiscussliulangmaoxinxiService extends IService<DiscussliulangmaoxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussliulangmaoxinxiVO> selectListVO(Wrapper<DiscussliulangmaoxinxiEntity> wrapper);
   	
   	DiscussliulangmaoxinxiVO selectVO(@Param("ew") Wrapper<DiscussliulangmaoxinxiEntity> wrapper);
   	
   	List<DiscussliulangmaoxinxiView> selectListView(Wrapper<DiscussliulangmaoxinxiEntity> wrapper);
   	
   	DiscussliulangmaoxinxiView selectView(@Param("ew") Wrapper<DiscussliulangmaoxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussliulangmaoxinxiEntity> wrapper);

   	

}

