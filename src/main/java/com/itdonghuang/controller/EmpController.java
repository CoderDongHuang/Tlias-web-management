package com.itdonghuang.controller;

import com.itdonghuang.pojo.Emp;
import com.itdonghuang.pojo.PageBean;
import com.itdonghuang.pojo.Result;
import com.itdonghuang.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * 员工管理Controller
 */
//员工查询
@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController {

    @Autowired
    private  EmpService empService;

    @GetMapping
    //@RequestParam(defaultValue = "1")可以设置默认值
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Short gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end){
        log.info("分页查询，参数：{},{},{},{},{},{}",page,pageSize,name,gender,begin,end);
        // 调用service分页查询
        PageBean pageBean =empService.page(page,pageSize,name,gender,begin,end);
        return Result.success(pageBean);
    }

    //删除员工
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids) {
        log.info("根据id删除员工:ids{}",ids);
        empService.delete(ids);
        return Result.success();
    }

    //新增员工
    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("新增员工，emp：{}",emp);
        empService.save(emp);
        return Result.success();
    }

    //查询回显
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据id查询员工信息:{}",id);
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }

    //修改员工信息
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工信息:{}",emp);
        empService.update(emp);
        return Result.success();
    }
}
