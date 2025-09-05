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


import com.cl.dao.GoupiaodingdanDao;
import com.cl.entity.GoupiaodingdanEntity;
import com.cl.service.GoupiaodingdanService;
import com.cl.entity.view.GoupiaodingdanView;

@Service("goupiaodingdanService")
public class GoupiaodingdanServiceImpl extends ServiceImpl<GoupiaodingdanDao, GoupiaodingdanEntity> implements GoupiaodingdanService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<GoupiaodingdanEntity> page = this.selectPage(
                new Query<GoupiaodingdanEntity>(params).getPage(),
                new EntityWrapper<GoupiaodingdanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<GoupiaodingdanEntity> wrapper) {
		  Page<GoupiaodingdanView> page =new Query<GoupiaodingdanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<GoupiaodingdanView> selectListView(Wrapper<GoupiaodingdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public GoupiaodingdanView selectView(Wrapper<GoupiaodingdanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
