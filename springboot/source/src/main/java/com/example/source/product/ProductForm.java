package com.example.source.product;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductForm {
    @NotEmpty(message = "제목은 필수 항목입니다.")
    @Size(max=100)
    private String name;

    @NotNull(message = "가격은 필수 항목입니다.")
    private Integer price;

    @NotEmpty(message = "설명은 필수 항목입니다.")
    @Size(max=200)
    private String description;


}
