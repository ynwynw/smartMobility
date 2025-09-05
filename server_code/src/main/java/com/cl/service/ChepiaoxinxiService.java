package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ChepiaoxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChepiaoxinxiView;


/**
 * 车票信息
 *
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface ChepiaoxinxiService extends IService<ChepiaoxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChepiaoxinxiView> selectListView(Wrapper<ChepiaoxinxiEntity> wrapper);
   	
   	ChepiaoxinxiView selectView(@Param("ew") Wrapper<ChepiaoxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChepiaoxinxiEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ChepiaoxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ChepiaoxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ChepiaoxinxiEntity> wrapper);



}

