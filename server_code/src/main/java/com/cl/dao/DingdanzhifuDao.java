package com.cl.dao;

import com.cl.entity.DingdanzhifuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DingdanzhifuView;


/**
 * 订单支付
 * 
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface DingdanzhifuDao extends BaseMapper<DingdanzhifuEntity> {
	
	List<DingdanzhifuView> selectListView(@Param("ew") Wrapper<DingdanzhifuEntity> wrapper);

	List<DingdanzhifuView> selectListView(Pagination page,@Param("ew") Wrapper<DingdanzhifuEntity> wrapper);
	
	DingdanzhifuView selectView(@Param("ew") Wrapper<DingdanzhifuEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DingdanzhifuEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DingdanzhifuEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DingdanzhifuEntity> wrapper);



}
