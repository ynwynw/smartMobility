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

import com.cl.entity.GongjiaoluxianEntity;
import com.cl.entity.view.GongjiaoluxianView;

import com.cl.service.GongjiaoluxianService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 公交路线
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
@RestController
@RequestMapping("/gongjiaoluxian")
public class GongjiaoluxianController {
    @Autowired
    private GongjiaoluxianService gongjiaoluxianService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GongjiaoluxianEntity gongjiaoluxian,
                                                                                                                                            HttpServletRequest request){
                                    EntityWrapper<GongjiaoluxianEntity> ew = new EntityWrapper<GongjiaoluxianEntity>();
                                                                                                                                                                                                                        
        
        
        PageUtils page = gongjiaoluxianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gongjiaoluxian), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,GongjiaoluxianEntity gongjiaoluxian,
		HttpServletRequest request){
        EntityWrapper<GongjiaoluxianEntity> ew = new EntityWrapper<GongjiaoluxianEntity>();

		PageUtils page = gongjiaoluxianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gongjiaoluxian), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GongjiaoluxianEntity gongjiaoluxian){
       	EntityWrapper<GongjiaoluxianEntity> ew = new EntityWrapper<GongjiaoluxianEntity>();
      	ew.allEq(MPUtil.allEQMapPre( gongjiaoluxian, "gongjiaoluxian")); 
        return R.ok().put("data", gongjiaoluxianService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GongjiaoluxianEntity gongjiaoluxian){
        EntityWrapper< GongjiaoluxianEntity> ew = new EntityWrapper< GongjiaoluxianEntity>();
 		ew.allEq(MPUtil.allEQMapPre( gongjiaoluxian, "gongjiaoluxian")); 
		GongjiaoluxianView gongjiaoluxianView =  gongjiaoluxianService.selectView(ew);
		return R.ok("查询公交路线成功").put("data", gongjiaoluxianView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GongjiaoluxianEntity gongjiaoluxian = gongjiaoluxianService.selectById(id);
		gongjiaoluxian = gongjiaoluxianService.selectView(new EntityWrapper<GongjiaoluxianEntity>().eq("id", id));
        return R.ok().put("data", gongjiaoluxian);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GongjiaoluxianEntity gongjiaoluxian = gongjiaoluxianService.selectById(id);
		gongjiaoluxian = gongjiaoluxianService.selectView(new EntityWrapper<GongjiaoluxianEntity>().eq("id", id));
        return R.ok().put("data", gongjiaoluxian);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody GongjiaoluxianEntity gongjiaoluxian, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(gongjiaoluxian);
        gongjiaoluxianService.insert(gongjiaoluxian);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody GongjiaoluxianEntity gongjiaoluxian, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(gongjiaoluxian);
        gongjiaoluxianService.insert(gongjiaoluxian);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody GongjiaoluxianEntity gongjiaoluxian, HttpServletRequest request){
        //ValidatorUtils.validateEntity(gongjiaoluxian);
        gongjiaoluxianService.updateById(gongjiaoluxian);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        gongjiaoluxianService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
