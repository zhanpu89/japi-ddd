package top.v5it.japi.ddd.example.member.service;

import top.v5it.japi.ddd.example.member.entity.MemberLevel;

/**
 * @author zhanpu
 * @date 2023/11/9
 */
public interface MemberLevelService {

    String SERVICE_NAME = "memberLevelService";

    void add(MemberLevel entity);

    void modify(MemberLevel entity);

    MemberLevel searchById(Long id);

    MemberLevel cacLevel(Integer totalPoints);
}
