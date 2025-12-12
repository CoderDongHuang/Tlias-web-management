package com.itdonghuang.mapper;

import com.itdonghuang.pojo.Emp;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

/**
 * 员工管理
 */
@Mapper
public interface EmpMapper {

//    //查询总记录数
//    @Select("select count(*) from emp")
//    public long count();
//
//    //分页查询，获取数据（起始索引，每一页展示记录数）
//    @Select("select * from emp limit #{start},#{pageSize}")
//    public List<Emp> page(Integer start, Integer pageSize);

    //使用PageHelper分页查询
    //@Select("select * from emp ")
    public List<Emp> list(String name, Short gender, LocalDate begin, LocalDate end);

    //员工删除
    void delete(List<Integer> ids);

    //新增员工
    @Insert("insert into emp(username,name,gender,image,job,entrydate,dept_id,create_time,update_time)" +
            "values(#{username},#{name},#{gender},#{image},#{job},#{entrydate},#{deptId},#{createTime},#{updateTime}) ")
    void insert(Emp emp);

    //根据id查询员工
    @Select("select * from emp where id = #{id}")
    Emp getById(Integer id);

    //修改员工信息
    void update(Emp emp);

    //员工登录
    @Select("select * from emp where username = #{username} and password = #{password}")
    Emp getByUsernameAndPassword(Emp emp);
}
