package com.example.myshop.goods.vo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class ImageFileVO {
    private int goods_id;
	private int image_id;
	private String fileName;
	private String fileType;
	private String reg_id;

}
