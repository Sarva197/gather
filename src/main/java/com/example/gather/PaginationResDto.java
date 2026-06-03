package com.example.gather;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
@Builder
public class PaginationResDto<T> {
    private List<T> data;
    private int index;
    private int size;
    private int count;
    private int total;

    public static <T> PaginationResDto from(Page<T> page){
        return PaginationResDto.<T>builder()
                .data(page.getContent())
                .index(page.getNumber())
                .size(page.getSize())
                .total(page.getTotalPages())
                .build();
    }

}
