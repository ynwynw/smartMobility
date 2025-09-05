package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.GongjiaoluxianEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GongjiaoluxianView;


/**
 * 公交路线
 *
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface GongjiaoluxianService extends IService<GongjiaoluxianEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<GongjiaoluxianView> selectListView(Wrapper<GongjiaoluxianEntity> wrapper);
   	
   	GongjiaoluxianView selectView(@Param("ew") Wrapper<GongjiaoluxianEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<GongjiaoluxianEntity> wrapper);
   	
   
}

