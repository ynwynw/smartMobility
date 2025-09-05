package com.cl.dao;

import com.cl.entity.GongjiaoluxianEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.GongjiaoluxianView;


/**
 * 公交路线
 * 
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
public interface GongjiaoluxianDao extends BaseMapper<GongjiaoluxianEntity> {
	
	List<GongjiaoluxianView> selectListView(@Param("ew") Wrapper<GongjiaoluxianEntity> wrapper);

	List<GongjiaoluxianView> selectListView(Pagination page,@Param("ew") Wrapper<GongjiaoluxianEntity> wrapper);
	
	GongjiaoluxianView selectView(@Param("ew") Wrapper<GongjiaoluxianEntity> wrapper);


}
