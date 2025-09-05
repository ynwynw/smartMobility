package com.cl.dao;

import com.cl.entity.PingjiafankuiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.PingjiafankuiView;


/**
 * 评价反馈
 * 
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface PingjiafankuiDao extends BaseMapper<PingjiafankuiEntity> {
	
	List<PingjiafankuiView> selectListView(@Param("ew") Wrapper<PingjiafankuiEntity> wrapper);

	List<PingjiafankuiView> selectListView(Pagination page,@Param("ew") Wrapper<PingjiafankuiEntity> wrapper);
	
	PingjiafankuiView selectView(@Param("ew") Wrapper<PingjiafankuiEntity> wrapper);


}
