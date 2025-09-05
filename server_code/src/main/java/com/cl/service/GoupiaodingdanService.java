package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.GoupiaodingdanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GoupiaodingdanView;


/**
 * 购票订单
 *
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface GoupiaodingdanService extends IService<GoupiaodingdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GoupiaodingdanView> selectListView(Wrapper<GoupiaodingdanEntity> wrapper);
   	
   	GoupiaodingdanView selectView(@Param("ew") Wrapper<GoupiaodingdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GoupiaodingdanEntity> wrapper);
   	
   
}

