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

import com.cl.entity.GoupiaodingdanEntity;
import com.cl.entity.view.GoupiaodingdanView;

import com.cl.service.GoupiaodingdanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 购票订单
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-24 14:38:03
 */
@RestController
@RequestMapping("/goupiaodingdan")
public class GoupiaodingdanController {
    @Autowired
    private GoupiaodingdanService goupiaodingdanService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GoupiaodingdanEntity goupiaodingdan,
                                                                                                                                                                                                                                            HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                                                                                                                                                                                                    if(tableName.equals("yonghu")) {
                    goupiaodingdan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                        EntityWrapper<GoupiaodingdanEntity> ew = new EntityWrapper<GoupiaodingdanEntity>();
                                                                                                                                                                                                                                                                                                                                                                                        
        
        
        PageUtils page = goupiaodingdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, goupiaodingdan), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,GoupiaodingdanEntity goupiaodingdan,
		HttpServletRequest request){
        EntityWrapper<GoupiaodingdanEntity> ew = new EntityWrapper<GoupiaodingdanEntity>();

		PageUtils page = goupiaodingdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, goupiaodingdan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GoupiaodingdanEntity goupiaodingdan){
       	EntityWrapper<GoupiaodingdanEntity> ew = new EntityWrapper<GoupiaodingdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( goupiaodingdan, "goupiaodingdan")); 
        return R.ok().put("data", goupiaodingdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GoupiaodingdanEntity goupiaodingdan){
        EntityWrapper< GoupiaodingdanEntity> ew = new EntityWrapper< GoupiaodingdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( goupiaodingdan, "goupiaodingdan")); 
		GoupiaodingdanView goupiaodingdanView =  goupiaodingdanService.selectView(ew);
		return R.ok("查询购票订单成功").put("data", goupiaodingdanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GoupiaodingdanEntity goupiaodingdan = goupiaodingdanService.selectById(id);
		goupiaodingdan = goupiaodingdanService.selectView(new EntityWrapper<GoupiaodingdanEntity>().eq("id", id));
        return R.ok().put("data", goupiaodingdan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GoupiaodingdanEntity goupiaodingdan = goupiaodingdanService.selectById(id);
		goupiaodingdan = goupiaodingdanService.selectView(new EntityWrapper<GoupiaodingdanEntity>().eq("id", id));
        return R.ok().put("data", goupiaodingdan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody GoupiaodingdanEntity goupiaodingdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(goupiaodingdan);
        goupiaodingdanService.insert(goupiaodingdan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody GoupiaodingdanEntity goupiaodingdan, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(goupiaodingdan);
        goupiaodingdanService.insert(goupiaodingdan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody GoupiaodingdanEntity goupiaodingdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(goupiaodingdan);
        goupiaodingdanService.updateById(goupiaodingdan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        goupiaodingdanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
