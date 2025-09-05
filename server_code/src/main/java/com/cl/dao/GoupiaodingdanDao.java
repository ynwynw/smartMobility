package com.cl.dao;

import com.cl.entity.GoupiaodingdanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GoupiaodingdanView;


/**
 * 购票订单
 * 
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface GoupiaodingdanDao extends BaseMapper<GoupiaodingdanEntity> {
	
	List<GoupiaodingdanView> selectListView(@Param("ew") Wrapper<GoupiaodingdanEntity> wrapper);

	List<GoupiaodingdanView> selectListView(Pagination page,@Param("ew") Wrapper<GoupiaodingdanEntity> wrapper);
	
	GoupiaodingdanView selectView(@Param("ew") Wrapper<GoupiaodingdanEntity> wrapper);


}
