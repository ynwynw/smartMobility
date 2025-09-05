package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.PingjiafankuiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.PingjiafankuiView;


/**
 * 评价反馈
 *
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface PingjiafankuiService extends IService<PingjiafankuiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PingjiafankuiView> selectListView(Wrapper<PingjiafankuiEntity> wrapper);
   	
   	PingjiafankuiView selectView(@Param("ew") Wrapper<PingjiafankuiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<PingjiafankuiEntity> wrapper);
   	
   
}

