package top.v5it.japi.ddd.core.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import top.v5it.japi.ddd.core.dao.BasicDao;

/**
 * @author zhanpu
 * @date 2023/3/10
 */
public class BasicServiceImpl<D extends BasicDao> {

    @Autowired
    protected D basicDao;

}
