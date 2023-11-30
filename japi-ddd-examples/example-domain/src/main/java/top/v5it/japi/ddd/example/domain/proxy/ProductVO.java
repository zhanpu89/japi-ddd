package top.v5it.japi.ddd.example.domain.proxy;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author zhanpu
 * @date 2023/11/16
 */
@Data
public class ProductVO implements Serializable {

    private static final long serialVersionUID = 678733639417373679L;
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
}
