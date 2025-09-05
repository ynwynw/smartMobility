package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.ChezhanxinxiEntity;
import com.cl.entity.view.ChezhanxinxiView;

import com.cl.service.ChezhanxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 车站信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
@RestController
@RequestMapping("/chezhanxinxi")
public class ChezhanxinxiController {
    @Autowired
    private ChezhanxinxiService chezhanxinxiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChezhanxinxiEntity chezhanxinxi,
                                                                                                                    HttpServletRequest request){
                                    EntityWrapper<ChezhanxinxiEntity> ew = new EntityWrapper<ChezhanxinxiEntity>();
                                                                                                                                                                                
        
        
        PageUtils page = chezhanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chezhanxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChezhanxinxiEntity chezhanxinxi,
		HttpServletRequest request){
        EntityWrapper<ChezhanxinxiEntity> ew = new EntityWrapper<ChezhanxinxiEntity>();

		PageUtils page = chezhanxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chezhanxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChezhanxinxiEntity chezhanxinxi){
       	EntityWrapper<ChezhanxinxiEntity> ew = new EntityWrapper<ChezhanxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chezhanxinxi, "chezhanxinxi")); 
        return R.ok().put("data", chezhanxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChezhanxinxiEntity chezhanxinxi){
        EntityWrapper< ChezhanxinxiEntity> ew = new EntityWrapper< ChezhanxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chezhanxinxi, "chezhanxinxi")); 
		ChezhanxinxiView chezhanxinxiView =  chezhanxinxiService.selectView(ew);
		return R.ok("查询车站信息成功").put("data", chezhanxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChezhanxinxiEntity chezhanxinxi = chezhanxinxiService.selectById(id);
		chezhanxinxi = chezhanxinxiService.selectView(new EntityWrapper<ChezhanxinxiEntity>().eq("id", id));
        return R.ok().put("data", chezhanxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChezhanxinxiEntity chezhanxinxi = chezhanxinxiService.selectById(id);
		chezhanxinxi = chezhanxinxiService.selectView(new EntityWrapper<ChezhanxinxiEntity>().eq("id", id));
        return R.ok().put("data", chezhanxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChezhanxinxiEntity chezhanxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chezhanxinxi);
        chezhanxinxiService.insert(chezhanxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChezhanxinxiEntity chezhanxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chezhanxinxi);
        chezhanxinxiService.insert(chezhanxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChezhanxinxiEntity chezhanxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chezhanxinxi);
        chezhanxinxiService.updateById(chezhanxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        chezhanxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	






    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,ChezhanxinxiEntity chezhanxinxi, HttpServletRequest request){
        EntityWrapper<ChezhanxinxiEntity> ew = new EntityWrapper<ChezhanxinxiEntity>();
        int count = chezhanxinxiService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chezhanxinxi), params), params));
        return R.ok().put("data", count);
    }



}
