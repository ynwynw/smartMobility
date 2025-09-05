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


import com.cl.dao.ChezhanxinxiDao;
import com.cl.entity.ChezhanxinxiEntity;
import com.cl.service.ChezhanxinxiService;
import com.cl.entity.view.ChezhanxinxiView;

@Service("chezhanxinxiService")
public class ChezhanxinxiServiceImpl extends ServiceImpl<ChezhanxinxiDao, ChezhanxinxiEntity> implements ChezhanxinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChezhanxinxiEntity> page = this.selectPage(
                new Query<ChezhanxinxiEntity>(params).getPage(),
                new EntityWrapper<ChezhanxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChezhanxinxiEntity> wrapper) {
		  Page<ChezhanxinxiView> page =new Query<ChezhanxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ChezhanxinxiView> selectListView(Wrapper<ChezhanxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChezhanxinxiView selectView(Wrapper<ChezhanxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
