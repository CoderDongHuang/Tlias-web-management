package com.itdonghuang.controller;

import com.itdonghuang.pojo.Dept;
import com.itdonghuang.pojo.Result;
import com.itdonghuang.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * 部门管理Controller
 */
@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    //使用Slf4j注解就不需要下面这个了
    //private static Logger log = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;

    //@RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping
    public Result list(){
        log.info("查询全部部门信息");

        //调用deptservice查询部门数据
        List<Dept> deptList = deptService.list();

        return Result.success(deptList);
    }

    //删除部门
    @DeleteMapping("{id}")
    public Result delete(@PathVariable Integer id) {

        log.info("根据id删除部门:{}",id);

        //调用deptservice删除部门数据
        deptService.delete(id);
        return Result.success();
    }

    //新增部门
    @PostMapping
    public Result add(@RequestBody Dept dept) {

        log.info("新增部门:{}",dept);

        //调用deptservice新增部门数据
        deptService.add(dept);
        return Result.success();
    }

    //根据id查询部门
    @GetMapping("{id}")
    public Result get(@PathVariable Integer id) {

        log.info("根据id查询部门:{}",id);

        //调用deptservice查询部门数据
        Dept dept = deptService.get(id);
        return Result.success(dept);
    }

    //修改部门
    @PutMapping
    public Result update(@RequestBody Dept dept) {

        log.info("修改部门:{}",dept);

        //调用deptservice修改部门数据
        deptService.update(dept);
        return Result.success();
    }
}
