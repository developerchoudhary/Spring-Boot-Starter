package com.aman.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class PageResponse<T> {

    private List<T> data;
    private int page;
    private int size;
    private int totalPage;
    private Long total;
}
