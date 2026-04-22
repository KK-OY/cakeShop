package com.hnkjzy.cakeshop.entity;

import lombok.Data;
import java.io.Serializable;
import java.util.List;

@Data
public class PageResult<T> implements Serializable {
    private long total;
    private List<T> list;
    private int pageNum;
    private int pageSize;
    private int pages;

    public PageResult() {}

    public PageResult(long total, List<T> list, int pageNum, int pageSize, int pages) {
        this.total = total;
        this.list = list;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.pages = pages;
    }
}
