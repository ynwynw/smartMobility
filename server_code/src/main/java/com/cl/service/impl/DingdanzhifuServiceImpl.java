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


import com.cl.dao.DingdanzhifuDao;
import com.cl.entity.DingdanzhifuEntity;
import com.cl.service.DingdanzhifuService;
import com.cl.entity.view.DingdanzhifuView;

@Service("dingdanzhifuService")
public class DingdanzhifuServiceImpl extends ServiceImpl<DingdanzhifuDao, DingdanzhifuEntity> implements DingdanzhifuService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DingdanzhifuEntity> page = this.selectPage(
                new Query<DingdanzhifuEntity>(params).getPage(),
                new EntityWrapper<DingdanzhifuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DingdanzhifuEntity> wrapper) {
		  Page<DingdanzhifuView> page =new Query<DingdanzhifuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DingdanzhifuView> selectListView(Wrapper<DingdanzhifuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DingdanzhifuView selectView(Wrapper<DingdanzhifuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<DingdanzhifuEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<DingdanzhifuEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<DingdanzhifuEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
