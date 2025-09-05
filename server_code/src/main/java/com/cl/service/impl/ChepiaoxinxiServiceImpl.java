package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.ChepiaoxinxiDao;
import com.cl.entity.ChepiaoxinxiEntity;
import com.cl.service.ChepiaoxinxiService;
import com.cl.entity.view.ChepiaoxinxiView;

@Service("chepiaoxinxiService")
public class ChepiaoxinxiServiceImpl extends ServiceImpl<ChepiaoxinxiDao, ChepiaoxinxiEntity> implements ChepiaoxinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChepiaoxinxiEntity> page = this.selectPage(
                new Query<ChepiaoxinxiEntity>(params).getPage(),
                new EntityWrapper<ChepiaoxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChepiaoxinxiEntity> wrapper) {
		  Page<ChepiaoxinxiView> page =new Query<ChepiaoxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ChepiaoxinxiView> selectListView(Wrapper<ChepiaoxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChepiaoxinxiView selectView(Wrapper<ChepiaoxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ChepiaoxinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ChepiaoxinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ChepiaoxinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
