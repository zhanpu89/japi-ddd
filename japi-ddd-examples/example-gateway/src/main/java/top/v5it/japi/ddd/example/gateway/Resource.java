package top.v5it.japi.ddd.example.gateway;

import lombok.Data;

import java.io.Serializable;

/**
 * @author zhanpu
 * @date 2023/11/21
 */
@Data
public class Resource<T> implements Serializable {
    private static final long serialVersionUID = 768012541049357307L;

    private Integer resourceType;
    private T resource;
}
