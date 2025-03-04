package top.v5it.japi.core.test;

import cn.hutool.core.lang.func.LambdaUtil;
import cn.hutool.core.text.StrSplitter;
import cn.hutool.core.text.finder.CharFinder;
import cn.hutool.core.text.split.SplitIter;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import org.junit.Test;
import top.v5it.japi.ddd.core.entity.ErrorResult;

import java.util.Arrays;
import java.util.List;
import java.util.Spliterators;
import java.util.function.Predicate;

/**
 * @author zhanpu
 * @date 2023/11/9
 */
public class StringTest {

    @Test
    public void subTest() {
        String s = "404 : \"{<EOL>  \"timestamp\" : \"2023-11-09T16:20:23.675\",<EOL>  \"status\" : 404,<EOL>  \"error\" : \"NOT_FOUND\",<EOL>  \"message\" : \"请求资源不存在\",<EOL>  \"path\" : \"/orm/member1/search_by_id\"<EOL>}\"";
        // 移除前缀和后缀多余字符，只保留 JSON 数据部分
        String json = s.substring(s.indexOf("{"), s.lastIndexOf("}") + 1);
        // 替换<EOL>标记为空字符串
        json = json.replace("<EOL>", "");

//        final ErrorResult errorResult = JSONUtil.toBean(json, ErrorResult.class);
        System.out.println(JSONUtil.parseObj(json));

    }

    @Test
    public void splitTest() {
        String s = "[1, 2, 3]";
        final List<String> strings = Arrays.asList("1", "2", "3");
        s = StrUtil.removeAll(s, '[', ']');
        final List<String> split = StrUtil.splitTrim(s, ",");
        for (String s1 : split) {
            System.out.println(s1);
        }
    }

    @Test
    public void test() {
        final String fieldName = LambdaUtil.getFieldName(TestEntity::getName);
        System.out.println(fieldName);

        Predicate<String> predicate = t -> "a".equals(t);
        System.out.println(predicate.negate().test("b"));
    }
}
