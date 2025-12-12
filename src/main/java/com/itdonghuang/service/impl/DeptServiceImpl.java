package com.itdonghuang.service.impl;

import com.itdonghuang.mapper.DeptMapper;
import com.itdonghuang.pojo.Dept;
import com.itdonghuang.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    //查询部门
    @Override
    public List<Dept> list() {

        return deptMapper.list();
    }

    //删除部门
    @Override
    public void delete(Integer id) {
        deptMapper.deleteById(id);
    }

    //添加部门
    @Override
    public void add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());

        deptMapper.insert(dept);
    }

    //根据id查询部门
    @Override
    public Dept get(Integer id) {
        return deptMapper.getById(id);
    }

    //修改部门
    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}
