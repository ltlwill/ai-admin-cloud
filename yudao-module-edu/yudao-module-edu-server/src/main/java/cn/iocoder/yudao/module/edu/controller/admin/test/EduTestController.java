package cn.iocoder.yudao.module.edu.controller.admin.test;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "管理后台 - EDU 测试")
@RestController
@RequestMapping("/open-api/edu/demo")
@Validated
public class EduTestController {

    @GetMapping("/test")
    @Operation(summary = "测试")
    public String test(){
        return "edu test";
    }
}
