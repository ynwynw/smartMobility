package com.cl.dao;

import com.cl.entity.ChezhanxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChezhanxinxiView;


/**
 * 车站信息
 * 
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface ChezhanxinxiDao extends BaseMapper<ChezhanxinxiEntity> {
	
	List<ChezhanxinxiView> selectListView(@Param("ew") Wrapper<ChezhanxinxiEntity> wrapper);

	List<ChezhanxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<ChezhanxinxiEntity> wrapper);
	
	ChezhanxinxiView selectView(@Param("ew") Wrapper<ChezhanxinxiEntity> wrapper);


}
