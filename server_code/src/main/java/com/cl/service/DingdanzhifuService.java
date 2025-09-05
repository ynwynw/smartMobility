package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DingdanzhifuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DingdanzhifuView;


/**
 * 订单支付
 *
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface DingdanzhifuService extends IService<DingdanzhifuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DingdanzhifuView> selectListView(Wrapper<DingdanzhifuEntity> wrapper);
   	
   	DingdanzhifuView selectView(@Param("ew") Wrapper<DingdanzhifuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DingdanzhifuEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<DingdanzhifuEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<DingdanzhifuEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<DingdanzhifuEntity> wrapper);



}

