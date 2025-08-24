package com.crm.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageRequestVo {
    private int index;
    private int size;
    private boolean attendanceFilter;
    private List<FilterVo> filters;
    private List<String> columns;
}
