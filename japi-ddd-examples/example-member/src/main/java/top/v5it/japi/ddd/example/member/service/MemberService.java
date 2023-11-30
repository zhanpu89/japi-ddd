package top.v5it.japi.ddd.example.member.service;

import top.v5it.japi.ddd.example.member.entity.Member;

/**
 * 会员服务
 *
 * @author zhanpu
 * @date 2023/10/26
 */
public interface MemberService {

    String SERVICE_NAME = "memberService";

    void registration(Member entity);

    void modify(Member entity);

    Member searchById(Long id);

}
