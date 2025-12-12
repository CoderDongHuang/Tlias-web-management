package com.itdonghuang.controller;


import com.itdonghuang.pojo.Result;
import com.itdonghuang.utils.AliOSSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    @Autowired
    private AliOSSUtils aliOSSUtils;

    //本地存储(前端无法直接访问，磁盘空间限制，磁盘损坏)
//    @PostMapping("/upload")
//    public Result upload(String username, Integer  age, MultipartFile image) throws Exception{
//        log.info("文件上传:{},{},{}",username,age,image);
//
//        //获取原始文件名 - 1.jpg
//        String originalFilename = image.getOriginalFilename();
//
//        //构建唯一文件名（不能重复）- uuid(通用唯一识别码) 3F2504E0-4F89-11D3-9A0C-0305E82C3301
//        int index =originalFilename.lastIndexOf(".");
//        String extname = originalFilename.substring(index);
//        String newFileName = UUID.randomUUID().toString() + extname;
//        log.info("新文件名:{}", newFileName);
//
//        //将文件上传存储在服务器的磁盘目录中 D:\WebServiceimage
//        image.transferTo(new java.io.File("D:\\WebServiceimage\\" + newFileName));
//
//        return Result.success();
//    }

    //阿里云存储
    @PostMapping("/upload")
    public Result upload(MultipartFile image) throws Exception{
        log.info("文件上传:{}",image.getOriginalFilename());
        //调用阿里云工具类进行上传
        String url =aliOSSUtils.upload(image);
        log.info("文件上传完成，文件访问的URL:{}",url);
        return Result.success(url);
    }
}
