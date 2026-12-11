package com.yoyo.demo.user;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record User(
        Long id,

        @NotBlank(message = "名字不能是空的")
        String name,

        @Min(value = 0, message = "年齡不能小於0")
        @Max(value = 150, message = "年齡不能大於150")

        int age
) {}

//record 內建方法 所以只要宣告 欄位的型別和名稱
