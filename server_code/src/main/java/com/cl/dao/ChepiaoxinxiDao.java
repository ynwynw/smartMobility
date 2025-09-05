package com.cl.dao;

import com.cl.entity.ChepiaoxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChepiaoxinxiView;


/**
 * 车票信息
 * 
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface ChepiaoxinxiDao extends BaseMapper<ChepiaoxinxiEntity> {
	
	List<ChepiaoxinxiView> selectListView(@Param("ew") Wrapper<ChepiaoxinxiEntity> wrapper);

	List<ChepiaoxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<ChepiaoxinxiEntity> wrapper);
	
	ChepiaoxinxiView selectView(@Param("ew") Wrapper<ChepiaoxinxiEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ChepiaoxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ChepiaoxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ChepiaoxinxiEntity> wrapper);



}
