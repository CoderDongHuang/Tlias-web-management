package com.itdonghuang.service;


import com.itdonghuang.pojo.Dept;

import java.util.List;

/**
 * 部门管理
 */

public interface DeptService {

    //查询所有部门的数据
    List<Dept> list();

    //删除部门
    void delete(Integer id);

    //添加部门
    void add(Dept dept);

    //根据id查询部门
    Dept get(Integer id);

    //修改部门
    void update(Dept dept);
}
